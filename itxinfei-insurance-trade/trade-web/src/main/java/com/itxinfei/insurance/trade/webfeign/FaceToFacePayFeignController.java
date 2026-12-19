package com.itxinfei.insurance.trade.webfeign;

import com.itxinfei.insurance.trade.face.FaceToFacePayFace;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName FaceToFacePayController.java
 * @Description 面对面支付
 */
@RequestMapping("trade-face-to-face-feign")
@RestController
public class FaceToFacePayFeignController {

    @Autowired
    FaceToFacePayFace faceToFacePayFace;

    /***
     * @description 扫码-用户扫商家，完成付款
     * @param tradeVO 订单
     * @return  支付结果
     */
    @PostMapping("pay")
    TradeVO payTrade(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult = faceToFacePayFace.payTrade(tradeVO);
        return tradeVOResult;
    }

    /***
     * @description 生成交易付款码，待用户扫码付款
     * @param tradeVO 订单
     * @return  二维码路径
     */
    @PostMapping("precreate")
    TradeVO precreateTrade(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult = faceToFacePayFace.precreateTrade(tradeVO);
        return tradeVOResult;
    }

}
