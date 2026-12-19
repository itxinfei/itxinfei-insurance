package com.itxinfei.insurance.trade.adapter;

import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;

/**
 * @ClassName WapPayAdapter.java
 * @Description 原生APP支付适配
 */
public interface AppPayAdapter {

    /***
     * @description 外部商户APP唤起快捷SDK创建订单并支付
     * @param tradeVO 订单
     * @return  TradeVO对象中的placeOrderJson：阿里云form表单字符串、微信prepay_id标识
     */
    TradeVO appTrade(TradeVO tradeVO);
}
