package com.itxinfei.insurance.trade.hystrix;

import com.itxinfei.insurance.trade.feign.AppPayFeign;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import org.springframework.stereotype.Component;

/**
 * @ClassName AppPayHystrix.java
 * @Description TODO
 */
@Component
public class AppPayHystrix implements AppPayFeign {

    @Override
    public TradeVO appTrade(TradeVO tradeVO) {
        return null;
    }
}
