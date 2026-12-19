package com.itxinfei.insurance.trade.webfeign;

import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import com.itxinfei.insurance.trade.face.PeriodicPayFace;
import com.itxinfei.insurance.trade.service.ISignContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName PeriodicPayFeignController.java
 * @Description 周期性扣款
 */
@RequestMapping("trade-periodic-feign")
@RestController
public class PeriodicPayFeignController {

    @Autowired
    PeriodicPayFace periodicPayFace;

    @Autowired
    ISignContractService signContractService;

    /***
     * @description App支付并签约
     * @param tradeVO 交易单信息
     * @return
     */
    @PostMapping("app-pay-sign")
            TradeVO appPaySign(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult = periodicPayFace.appPaySign(tradeVO);
        return tradeVOResult;
    }

    /***
     * @description H5先签约
     * @param tradeVO 交易单信息
     * @return
     */
    @PostMapping("h5-sign-contract")
            TradeVO h5SignContract(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult = periodicPayFace.h5SignContract(tradeVO);
        return tradeVOResult;
    }

    /***
     * @description App支付并签约
     * @param tradeVO 交易单信息
     * @return
     */
    @PostMapping("h5-periodic-pay")
            TradeVO h5PeriodicPay(@RequestBody TradeVO tradeVO){
        TradeVO tradeVOResult = periodicPayFace.h5PeriodicPay(tradeVO);
        return tradeVOResult;
    }

    /***
     * @description 签约同步
     * @param warrantyNo 合同号
     * @param tradingChannel 交易渠道
     * @param agreementNo 签约号
     * @return
     */
    @PostMapping("sign-contract-sync/{warrantyNo}/{tradingChannel}/{agreementNo}")
        Boolean signContractSync(@PathVariable("warrantyNo") String warrantyNo,
                            @PathVariable("tradingChannel")String tradingChannel,
                            @PathVariable("agreementNo")String agreementNo){
        return signContractService.signContractSync(warrantyNo,tradingChannel,agreementNo);
    }

    /***
     * @description 关闭h5签约
     * @param warrantyNo 合同号
     * @return
     */
    @PostMapping("h5-close-sign-contract/{warrantyNo}/{tradingChannel}")
        Boolean h5CloseSignContract(@PathVariable("warrantyNo") String warrantyNo,
                        @PathVariable("tradingChannel")String tradingChannel){
        return signContractService.h5CloseSignContract(warrantyNo,tradingChannel);
    }
}
