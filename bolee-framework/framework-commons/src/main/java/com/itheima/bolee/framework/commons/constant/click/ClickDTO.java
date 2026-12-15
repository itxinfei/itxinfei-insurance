package com.itheima.bolee.framework.commons.constant.click;

import lombok.Data;

/**
 * ClickDTO
 *
 * @author: wgl
 * @describe: 点击传入对象
 * @date: 2022/12/28 10:10
 */
@Data
public class ClickDTO {

        private String requestId;

        private String host;

        private String hostAddress;

        private String requestUri;

        private String requestMethod;

        private String requesBody;

        private String responseBody;

        private String responseCode;

        private String responseMsg;

        private Long userId;

        private String userName;

        private String businessType;

        private String deviceNumber;

        private String companyNO;

        private String sex;
}
