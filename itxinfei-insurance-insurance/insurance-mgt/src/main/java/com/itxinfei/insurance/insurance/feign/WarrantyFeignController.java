package com.itxinfei.insurance.insurance.feign;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.WarrantyVO;
import com.itxinfei.insurance.insurance.service.IWarrantyOrderService;
import com.itxinfei.insurance.insurance.service.IWarrantyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险合同响应接口
 */
@Slf4j
@RestController
@RequestMapping("warranty-feign")
public class WarrantyFeignController {

    @Autowired
    IWarrantyService warrantyService;

    @Autowired
    IWarrantyOrderService warrantyOrderService;

    /***
     * @description 系统监听：清理合同保单
     * @param warrantyNo 订单合同号
     * @return: Boolean
     */
    @PostMapping("clean-warranty/{warrantyNo}")
            public Boolean cleanWarranty(@PathVariable("warrantyNo") String warrantyNo) {
        Boolean flag = warrantyService.cleanWarranty(warrantyNo);
        return flag;
    }

    /***
     * @description 计划任务:周期代扣
     * @return  扣款结果
     */
    @PostMapping("periodic-pay")
        public Boolean periodicPay() {
        return warrantyOrderService.periodicPay();
    }

    /***
     * @description 系统监听：同步合同支付结果
     * @param orderNo 订单合同号
     * @return: Boolean
     */
    @PostMapping("sync-payment/{orderNo}/{tradeState}")
            public Boolean syncPayment(@PathVariable("orderNo") String orderNo,@PathVariable("tradeState") String tradeState) {
        Boolean flag = warrantyOrderService.syncPayment(orderNo,tradeState);
        return flag;
    }

}
