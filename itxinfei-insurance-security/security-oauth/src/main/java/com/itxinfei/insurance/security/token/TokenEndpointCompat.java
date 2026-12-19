package com.itxinfei.insurance.security.token;

import com.itxinfei.insurance.framework.commons.constant.security.OauthConstant;
import com.itxinfei.insurance.security.base.UserAuth;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.Map;

/**
 * 令牌端点兼容层。
 *
 * <p>替代旧 {@code org.springframework.security.oauth2.provider.endpoint.TokenEndpoint}：
 * 负责客户端校验、密码类授权认证与刷新令牌，签发 RS256 JWT。对上游（登录处理器）保持
 * {@code postAccessToken(principal, parameters)} 的调用形态不变。</p>
 */
@Slf4j
@Component
public class TokenEndpointCompat {

    private static final String REFRESH_TOKEN_KEY = "refresh_token";

    @Autowired
    private ClientInfoService clientInfoService;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    public ResponseEntity<AccessToken> postAccessToken(Principal principal, Map<String, String> parameters) {
        String clientId = parameters.get(OauthConstant.CLIENT_ID_KEY);
        ClientInfo client = clientInfoService.load(clientId);
        if (client == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "无效的客户端");
        }
        if (!client.matchSecret(parameters.get(OauthConstant.CLIENT_SECRET_KEY))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "客户端密钥错误");
        }

        String grantType = parameters.get(OauthConstant.GRANT_TYPE_KEY);
        UserAuth userAuth;
        if (OauthConstant.GRANT_TYPE_REFRESH_TOKEN.equals(grantType)) {
            userAuth = fromRefreshToken(client, parameters.get(REFRESH_TOKEN_KEY));
        } else {
            userAuth = authenticate(parameters);
        }
        return ResponseEntity.ok(jwtTokenService.issue(userAuth, client));
    }

    private UserAuth authenticate(Map<String, String> parameters) {
        String username = parameters.get(OauthConstant.USER_NAME_KEY);
        String password = parameters.get(OauthConstant.PASSWORD_KEY);
        if (username == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "缺少用户名");
        }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password == null ? "" : password));
        if (!(authentication.getPrincipal() instanceof UserAuth)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "认证主体异常");
        }
        return (UserAuth) authentication.getPrincipal();
    }

    private UserAuth fromRefreshToken(ClientInfo client, String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "缺少刷新令牌");
        }
        try {
            JWTClaimsSet claims = jwtTokenService.parse(refreshToken);
            if (!jwtTokenService.isRefreshToken(claims)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "令牌类型错误");
            }
            String claimClientId = claims.getStringClaim(OauthConstant.CLIENT_ID_KEY);
            if (claimClientId != null && !claimClientId.equals(client.getClientId())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "刷新令牌与客户端不匹配");
            }
            return jwtTokenService.toUserAuth(claims);
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.warn("刷新令牌解析失败：{}", e.getMessage());
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "刷新令牌无效或已过期");
        }
    }
}