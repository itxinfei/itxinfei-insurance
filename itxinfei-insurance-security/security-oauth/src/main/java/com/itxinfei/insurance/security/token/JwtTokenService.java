package com.itxinfei.insurance.security.token;

import com.itxinfei.insurance.framework.commons.constant.security.OauthConstant;
import com.itxinfei.insurance.framework.commons.dto.security.DataSecurityVO;
import com.itxinfei.insurance.framework.commons.properties.SecurityConfigProperties;
import com.itxinfei.insurance.security.base.UserAuth;
import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.KeyPair;
import java.security.interfaces.RSAPrivateKey;
import java.text.ParseException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * JWT 令牌签发与解析（RS256，密钥来自 classpath:itxinfei.jks）。
 *
 * <p>替代旧 spring-security-oauth2 的 JwtAccessTokenConverter + DefaultTokenServices，
 * 保持原令牌载荷（用户、角色、资源、数据权限等增强字段）不变，网关仅验证签名与过期。</p>
 */
@Service
public class JwtTokenService {

    private static final String CLAIM_TOKEN_TYPE = "token_use";
    private static final String TOKEN_USE_ACCESS = "access";
    private static final String TOKEN_USE_REFRESH = "refresh";

    @Autowired
    private KeyPair keyPair;

    @Autowired
    private SecurityConfigProperties securityConfigProperties;

    public AccessToken issue(UserAuth userAuth, ClientInfo client) {
        long accessValidity = validAccessSeconds(client);
        long refreshValidity = validRefreshSeconds(client);
        String jti = UUID.randomUUID().toString().replace("-", "");
        String accessJwt = sign(buildClaims(userAuth, client, jti, TOKEN_USE_ACCESS, accessValidity));
        String refreshJwt = sign(buildClaims(userAuth, client, jti, TOKEN_USE_REFRESH, refreshValidity));

        AccessToken token = new AccessToken(accessJwt, accessValidity, new RefreshToken(refreshJwt, refreshValidity));
        token.setAdditionalInformation(enhancement(userAuth, accessValidity, jti));
        return token;
    }

    public AccessToken refresh(UserAuth userAuth, ClientInfo client) {
        return issue(userAuth, client);
    }

    public JWTClaimsSet parse(String token) throws ParseException {
        SignedJWT jwt = SignedJWT.parse(token);
        return jwt.getJWTClaimsSet();
    }

    public String sign(JWTClaimsSet claims) {
        try {
            JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.RS256)
                    .type(JOSEObjectType.JWT)
                    .keyID("itxinfei")
                    .build();
            SignedJWT jwt = new SignedJWT(header, claims);
            jwt.sign(new RSASSASigner((RSAPrivateKey) keyPair.getPrivate()));
            return jwt.serialize();
        } catch (Exception e) {
            throw new IllegalStateException("JWT 签发失败", e);
        }
    }

    private JWTClaimsSet buildClaims(UserAuth userAuth, ClientInfo client, String jti,
                                     String tokenUse, long validitySeconds) {
        long now = System.currentTimeMillis();
        JWTClaimsSet.Builder builder = new JWTClaimsSet.Builder()
                .subject(userAuth.getUsername())
                .jwtID(jti)
                .issueTime(new Date(now))
                .expirationTime(new Date(now + validitySeconds * 1000))
                .claim(CLAIM_TOKEN_TYPE, tokenUse)
                .claim(OauthConstant.CLIENT_ID_KEY, client.getClientId())
                .claim(OauthConstant.USER_ID_KEY, toText(userAuth.getId()))
                .claim(OauthConstant.REAL_NAME_KEY, toText(userAuth.getRealName()))
                .claim(OauthConstant.USER_NAME_KEY, toText(userAuth.getUsername()))
                .claim(OauthConstant.SEX_KEY, toText(userAuth.getSex()))
                .claim(OauthConstant.OPEN_ID_KEY, toText(userAuth.getOpenId()))
                .claim(OauthConstant.DEPT_NO_KEY, toText(userAuth.getDeptNo()))
                .claim(OauthConstant.POST_NO_KEY, toText(userAuth.getPostNo()))
                .claim(OauthConstant.MOBILE_KEY, toText(userAuth.getMobile()))
                .claim(OauthConstant.COMPANY_NO_KEY, toText(userAuth.getCompanyNo()))
                .claim(OauthConstant.ONLY_AUTHENTICATE_KEY, userAuth.getOnlyAuthenticate())
                .claim(OauthConstant.EXPIRES_IN_KEY, validitySeconds);
        if (client.getScope() != null) {
            builder.claim("scope", client.getScope());
        }
        if (userAuth.getResourceRequestPaths() != null) {
            builder.claim(OauthConstant.RESOURCS_KEY, new java.util.ArrayList<>(userAuth.getResourceRequestPaths()));
        }
        if (userAuth.getRoleLabels() != null) {
            builder.claim(OauthConstant.ROLES_KEY, new java.util.ArrayList<>(userAuth.getRoleLabels()));
        }
        return builder.build();
    }

    /**
     * 令牌增强信息：与 CacheTokenHandlerImpl 读取的 key 完全对齐。
     */
    private Map<String, Object> enhancement(UserAuth userAuth, long accessValidity, String jti) {
        Map<String, Object> map = new HashMap<>(16);
        map.put(OauthConstant.USER_ID_KEY, toText(userAuth.getId()));
        map.put(OauthConstant.JTI_KEY, jti);
        map.put(OauthConstant.MOBILE_KEY, toText(userAuth.getMobile()));
        map.put(OauthConstant.OPEN_ID_KEY, toText(userAuth.getOpenId()));
        map.put(OauthConstant.RESOURCS_KEY, userAuth.getResourceRequestPaths());
        map.put(OauthConstant.ROLES_KEY, userAuth.getRoleLabels());
        map.put(OauthConstant.USER_NAME_KEY, toText(userAuth.getUsername()));
        map.put(OauthConstant.SEX_KEY, toText(userAuth.getSex()));
        map.put(OauthConstant.CLIENT_ID_KEY, toText(userAuth.getClientId()));
        map.put(OauthConstant.REAL_NAME_KEY, toText(userAuth.getRealName()));
        map.put(OauthConstant.DEPT_NO_KEY, toText(userAuth.getDeptNo()));
        map.put(OauthConstant.POST_NO_KEY, toText(userAuth.getPostNo()));
        map.put(OauthConstant.ONLY_AUTHENTICATE_KEY, userAuth.getOnlyAuthenticate());
        map.put(OauthConstant.DATA_SECURITY_KEY, userAuth.getDataSecurityVO());
        map.put(OauthConstant.COMPANY_NO_KEY, toText(userAuth.getCompanyNo()));
        map.put(OauthConstant.EXPIRES_IN_KEY, accessValidity);
        return map;
    }

    /**
     * 由令牌载荷重建认证主体（刷新令牌时使用，避免重复远程查询）。
     */
    @SuppressWarnings("unchecked")
    public UserAuth toUserAuth(JWTClaimsSet claims) {
        try {
            UserAuth auth = new UserAuth();
            auth.setId(claims.getStringClaim(OauthConstant.USER_ID_KEY));
            auth.setUsername(claims.getStringClaim(OauthConstant.USER_NAME_KEY));
            auth.setRealName(claims.getStringClaim(OauthConstant.REAL_NAME_KEY));
            auth.setSex(claims.getStringClaim(OauthConstant.SEX_KEY));
            auth.setOpenId(claims.getStringClaim(OauthConstant.OPEN_ID_KEY));
            auth.setDeptNo(claims.getStringClaim(OauthConstant.DEPT_NO_KEY));
            auth.setPostNo(claims.getStringClaim(OauthConstant.POST_NO_KEY));
            auth.setMobile(claims.getStringClaim(OauthConstant.MOBILE_KEY));
            auth.setCompanyNo(claims.getStringClaim(OauthConstant.COMPANY_NO_KEY));
            auth.setClientId(claims.getStringClaim(OauthConstant.CLIENT_ID_KEY));
            auth.setOnlyAuthenticate((Boolean) claims.getClaim(OauthConstant.ONLY_AUTHENTICATE_KEY));
            Object dataSecurity = claims.getClaim(OauthConstant.DATA_SECURITY_KEY);
            if (dataSecurity instanceof DataSecurityVO) {
                auth.setDataSecurityVO((DataSecurityVO) dataSecurity);
            }
            Object resources = claims.getClaim(OauthConstant.RESOURCS_KEY);
            if (resources instanceof Collection) {
                auth.setResourceRequestPaths(new HashSet<>((Collection<String>) resources));
            }
            Object roles = claims.getClaim(OauthConstant.ROLES_KEY);
            if (roles instanceof Collection) {
                auth.setRoleLabels(new HashSet<>((Collection<String>) roles));
            }
            if (auth.getResourceRequestPaths() != null) {
                java.util.List<org.springframework.security.core.authority.SimpleGrantedAuthority> authorities =
                        new java.util.ArrayList<>();
                for (String path : auth.getResourceRequestPaths()) {
                    authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority(path));
                }
                auth.setAuthorities(authorities);
            }
            return auth;
    
        } catch (java.text.ParseException e) {
            throw new IllegalStateException("解析令牌载荷失败", e);
        }
    }

    public boolean isRefreshToken(JWTClaimsSet claims) {
        return TOKEN_USE_REFRESH.equals(claims.getClaim(CLAIM_TOKEN_TYPE));
    }

    private long validAccessSeconds(ClientInfo client) {
        int fromClient = client.accessTokenValiditySeconds();
        return fromClient > 0 ? fromClient : securityConfigProperties.getAccessTokenValiditySeconds();
    }

    private long validRefreshSeconds(ClientInfo client) {
        int fromClient = client.refreshTokenValiditySeconds();
        return fromClient > 0 ? fromClient : securityConfigProperties.getRefreshTokenValiditySeconds();
    }

    private String toText(Object value) {
        return value == null ? null : String.valueOf(value);
    }
}