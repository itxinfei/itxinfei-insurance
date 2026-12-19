package com.itxinfei.insurance.trade.hystrix;

import com.itxinfei.insurance.trade.feign.PagePayFeign;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import org.springframework.stereotype.Component;

/**
 * @ClassName PagePayHystrix.java
 * @Description TODO
 */
@Component
public class PagePayHystrix implements PagePayFeign {

    @Override
    public TradeVO pageTrade(TradeVO tradeVO) {
        return null;
    }
}
