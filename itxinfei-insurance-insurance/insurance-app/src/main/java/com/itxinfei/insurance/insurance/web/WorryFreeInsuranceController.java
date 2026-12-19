package com.itxinfei.insurance.insurance.web;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.WorryFreeCustomerInfoVO;
import com.itxinfei.insurance.insurance.dto.WorryFreeInsuranceMatchVO;
import com.itxinfei.insurance.insurance.dto.WorryFreeRiskItemVO;
import com.itxinfei.insurance.insurance.dto.WorryFreeSafeguardQuotaVO;
import com.itxinfei.insurance.insurance.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * WorryFreeInsuranceController
 *
 * @describe: 省心配controller
 * @date: 2022/12/28 10:10
 */
@Slf4j
@RestController
@RequestMapping("worry-free-insurance")
public class WorryFreeInsuranceController {

    @Autowired
    private IWorryFreeInsuranceService worryFreeInsuranceService;

    @Autowired
    private IRuleService ruleService;

    @Autowired
    private IWorryFreeRiskItemService worryFreeRiskItemService;

    @Autowired
    private IWorryFreeFlowNodeService worryFreeFlowNodeService;

    @Autowired
    private IWorryFreeSafeguardQuotaService worryFreeSafeguardQuotaService;

    @Autowired
    private IWorryFreeInsuranceMatchService worryFreeInsuranceMatchService;
    /**
     * 省心配首页
     * @return
     */
    @PostMapping("/index")
        public String index() {
        return "worryfree";
    }

    /**
     * 根据当前登录人从redis中获取对应的风险项
     * @return
     */
    @PostMapping("/flow-node/{customerInfoId}")
            public ResponseResult<List<String>> flowNode(@PathVariable("customerInfoId") String customerInfoId) {
        //获取流程节点数据
        List<String> res = worryFreeFlowNodeService.flowNode(Long.valueOf(customerInfoId));
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 根据当前登录人从redis中获取对应的风险项
     * @return
     */
    @PostMapping("/safeguard-assess/{customerInfoId}")
            public ResponseResult<WorryFreeSafeguardQuotaVO> safeguardAssess(@PathVariable("customerInfoId") String customerInfoId) {
        WorryFreeSafeguardQuotaVO res = worryFreeSafeguardQuotaService.findSaferQuota(Long.valueOf(customerInfoId));
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 根据当前登录人从redis中获取对应的风险项
     * @return
     */
    @PostMapping("/risk-analysis/{customerInfoId}")
            public ResponseResult<List<WorryFreeRiskItemVO>> findMyRiskItem(@PathVariable("customerInfoId") String customerInfoId) {
        List<WorryFreeRiskItemVO> res = worryFreeRiskItemService.findMyRiskItem(Long.valueOf(customerInfoId));
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 开始结算接口
     * @return
     */
    @PostMapping("/do-calculate")
        public ResponseResult<WorryFreeCustomerInfoVO> worryFree(@RequestBody WorryFreeCustomerInfoVO worryFreeCustomerInfoVO) {
        ruleService.buildBaseParams(worryFreeCustomerInfoVO);
        WorryFreeCustomerInfoVO res = ruleService.worryFreePairing(worryFreeCustomerInfoVO);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 获取推荐产品列表
     * @return
     */
    @PostMapping("/product-list/{customerInfoId}")
            public ResponseResult<List<WorryFreeInsuranceMatchVO>> productList(@PathVariable("customerInfoId") String customerInfoId) {
        List<WorryFreeInsuranceMatchVO> res = worryFreeInsuranceMatchService.productList(Long.valueOf(customerInfoId));
        return ResponseResultBuild.successBuild(res);
    }
}
