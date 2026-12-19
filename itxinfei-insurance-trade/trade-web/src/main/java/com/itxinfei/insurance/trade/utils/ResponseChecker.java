package com.itxinfei.insurance.trade.utils;

import com.itxinfei.insurance.trade.client.wechat.response.BasicResponse;

/**
 * @ClassName ResponseChecker.java
 * @Description 微信结果检查
 */
public class ResponseChecker {

    public static boolean success(BasicResponse response) {
        String code = response.getCode();
        return code.equals("200");
    }

}
