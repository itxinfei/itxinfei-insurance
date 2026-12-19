package com.itxinfei.insurance.points.feign;

import com.itxinfei.insurance.points.service.ICustomerReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName CustomerReportFeignController.java
 * @Description 用户统计
 */
@Slf4j
@RestController
@RequestMapping("customer-report-feign")
public class CustomerReportFeignController {

    @Autowired
    ICustomerReportService customerReportService;

    /**
     * 日新增用户数
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dnu-job/{reportTime}")
            public Boolean dnuJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dnuJob(reportTime);
    }

    /**
     * 日新增注册用户归属城市
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dnu-city-job/{reportTime}")
            public Boolean dnuCityJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dnuCityJob(reportTime);
    }

    /**
     * 用户日活跃数
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dau-job/{reportTime}")
            public Boolean dauJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dauJob(reportTime);
    }

    /**
     * 用户每时活跃数
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dau-time-job/{reportTime}")
            public Boolean dauTimeJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dauTimeJob(reportTime);
    }

    /**
     * 日访问量
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dpv-job/{reportTime}")
            public Boolean dpvJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dpvJob(reportTime);
    }

    /**
     * 日用户访问数
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("duv-job/{reportTime}")
            public Boolean duvJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.duvJob(reportTime);
    }

    /**
     * 用户日活跃数范围
     * @param reportTime 统计时间
     * @return 是否执行成功
     */
    @PostMapping("dau-range-job/{reportTime}")
            public Boolean dauRangeJob(@PathVariable("reportTime") String reportTime) {
        return customerReportService.dauRangeJob(reportTime);
    }
}
