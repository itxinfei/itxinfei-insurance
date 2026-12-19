package com.itxinfei.insurance.points.feign;

import com.itxinfei.insurance.points.service.IBusinessReportService;
import com.itxinfei.insurance.points.service.ISaleReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName SaleReportFeignController.java
 * @Description 销售统计
 */
@Slf4j
@RestController
@RequestMapping("sale-report-feign")
public class SaleReportFeignController {

    @Autowired
    ISaleReportService saleReportService;

    /**
     * 日投保额度明细
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("do-insure-details-day-job/{reportTime}")
            public Boolean doInsureDetailsDayJob(@PathVariable("reportTime") String reportTime) {
        return saleReportService.doInsureDetailDayJob(reportTime);
    }

    /**
     * 日投保分类明细
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("doInsure-category-job/{reportTime}")
            public Boolean doInsureCategoryJob(@PathVariable("reportTime") String reportTime) {
        return saleReportService.doInsureCategoryJob(reportTime);
    }

}
