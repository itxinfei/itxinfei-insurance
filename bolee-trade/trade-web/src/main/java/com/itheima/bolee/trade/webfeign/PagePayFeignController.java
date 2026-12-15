package com.itheima.bolee.trade.webfeign;

import com.itheima.bolee.trade.face.PagePayFace;
import com.itheima.bolee.framework.commons.dto.trade.TradeVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName PagePayController.java
 * @Description PC网页支付
 */
@RequestMapping("trade-page-feign")
@RestController
public class PagePayFeignController {

    @Autowired
    PagePayFace pagePayFace;

    /***
     * @description 生成交易表单，渲染后自动跳转支付宝或者微信引导用户完成支付
     * @param tradeVO 订单单
     * @return TradeVO对象中的placeOrderJson：阿里云form表单字符串、微信prepay_id标识
     */
    @PostMapping("trade-page/page-trade")
            @ApiOperationSupport(includeParameters ={"tradeVO.productOrderNo","tradeVO.returnUrl",
            "tradeVO.tradeAmount","tradeVO.tradeChannel","tradeVO.openId","tradeVO.memo"})
    TradeVO pageTrade(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult =  pagePayFace.pageTrade(tradeVO);
        return tradeVOResult;
    }
}
