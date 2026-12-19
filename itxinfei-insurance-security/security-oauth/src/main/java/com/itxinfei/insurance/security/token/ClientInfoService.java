package com.itxinfei.insurance.security.token;

import com.itxinfei.insurance.framework.commons.constant.security.OauthConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 客户端信息加载：沿用投保系统现有的 tab_client_details 表与 SQL。
 */
@Slf4j
@Component
public class ClientInfoService {

    private final JdbcTemplate jdbcTemplate;

    public ClientInfoService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ClientInfo load(String clientId) {
        if (clientId == null || clientId.isBlank()) {
            return null;
        }
        List<ClientInfo> list = jdbcTemplate.query(OauthConstant.SELECT_CLIENT_DETAILS_SQL,
                (rs, rowNum) -> {
                    ClientInfo c = new ClientInfo();
                    c.setClientId(rs.getString("client_id"));
                    c.setClientSecret(rs.getString("client_secret"));
                    c.setResourceIds(rs.getString("resource_ids"));
                    c.setScope(rs.getString("scope"));
                    c.setAuthorizedGrantTypes(rs.getString("authorized_grant_types"));
                    c.setWebServerRedirectUri(rs.getString("web_server_redirect_uri"));
                    c.setAuthorities(rs.getString("authorities"));
                    c.setAccessTokenValidity(rs.getInt("access_token_validity"));
                    c.setRefreshTokenValidity(rs.getInt("refresh_token_validity"));
                    c.setAdditionalInformation(rs.getString("additional_information"));
                    c.setAutoapprove(rs.getString("autoapprove"));
                    return c;
                }, clientId);
        if (list.isEmpty()) {
            log.warn("客户端不存在：{}", clientId);
            return null;
        }
        return list.get(0);
    }
}