package com.itxinfei.insurance.insurance.feign;

import com.itxinfei.insurance.framework.commons.dto.analysis.InsureCategoryDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.SaleReportDTO;
import com.itxinfei.insurance.insurance.service.IWarrantyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName SaleReportFeign.java
 * @Description 日投保明细服务接口
 */
@Slf4j
@RestController
@RequestMapping("sale-report-feign")
public class SaleReportFeignController {

    @Autowired
    IWarrantyService warrantyService;

    /**
     * 计划任务：日投保额度明细
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("do-insure-detail-day/{reportTime}")
        SaleReportDTO doInsureDetailDay(@PathVariable("reportTime")String reportTime){
        return warrantyService.doInsureDetailDay(reportTime);
    }

    /**
     * 计划任务：统计日投保分类明细
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("do-insure-category/{reportTime}")
        List<InsureCategoryDTO> doInsureCategory(@PathVariable("reportTime")String reportTime){
        return warrantyService.doInsureCategory(reportTime);
    }

}
