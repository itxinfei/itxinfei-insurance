package com.itxinfei.insurance.framework.commons.dto.log;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description：日志模块
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LogBusinessVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public LogBusinessVO(Long id, String dataState, String requestId, String host, String hostAddress, String requestUri, String requestMethod, String requestBody, String responseBody, int responseCode, String responseMsg, Long userId, String userName, String businessType, String deviceNumber, List<String> createdTimeQuerty, String companyNO,String sex,String lastReadUrl,String province,String city) {
        super(id, dataState);
        this.requestId = requestId;
        this.host = host;
        this.hostAddress = hostAddress;
        this.requestUri = requestUri;
        this.requestMethod = requestMethod;
        this.requestBody = requestBody;
        this.responseBody = responseBody;
        this.responseCode = responseCode;
        this.responseMsg = responseMsg;
        this.userId = userId;
        this.userName = userName;
        this.businessType = businessType;
        this.deviceNumber = deviceNumber;
        this.createdTimeQuerty = createdTimeQuerty;
        this.companyNO = companyNO;
        this.sex = sex;
        this.lastReadUrl = lastReadUrl;
        this.province = province;
        this.city = city;
    }

        private String requestId;

        private String host;

        private String hostAddress;

        private String requestUri;

        private String requestMethod;

        private String requestBody;

        private String responseBody;

        private int responseCode;

        private String responseMsg;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long userId;

        private String userName;

        private String businessType;

        private String deviceNumber;

        private List<String> createdTimeQuerty;

        private String companyNO;

        private String sex;

        private String lastReadUrl;

        private String province;

        private String city;

}