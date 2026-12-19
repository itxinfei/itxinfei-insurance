package com.itxinfei.insurance.trade.hystrix;

import com.itxinfei.insurance.trade.feign.WapPayFeign;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import org.springframework.stereotype.Component;

/**
 * @ClassName WapPayHystrix.java
 * @Description TODO
 */
@Component
public class WapPayHystrix implements WapPayFeign {

    @Override
    public TradeVO wapTrade(TradeVO tradeVO) {
        return null;
    }

    @Override
    public TradeVO closeTrade(TradeVO tradeVO) {
        return null;
    }
}
