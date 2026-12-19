package com.itxinfei.insurance.task.job;

import com.itxinfei.insurance.framework.commons.utils.EmptyUtil;
import com.itxinfei.insurance.points.feign.BusinessReportFeign;
import com.itxinfei.insurance.points.feign.CustomerReportFeign;
import com.itxinfei.insurance.points.feign.SaleReportFeign;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @ClassName ReportHandlerJob.java
 * @Description 报表分析处理
 */
@Component
public class ReportHandlerJob {

    @Autowired
    BusinessReportFeign businessReportFeign;

    @Autowired
    CustomerReportFeign customerReportFeign;

    @Autowired
    SaleReportFeign saleReportFeign;

    /**
     * 补全数据
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "complement")
    public void complement(String param){
        businessReportFeign.doInsureDpvJob(param);
        businessReportFeign.doInsureDuvJob(param);
        businessReportFeign.categoryDpvJob(param);
        businessReportFeign.doInsureGenderDuvJob(param);
        businessReportFeign.doInsureCityDuvJob(param);
        businessReportFeign.doInsureConversionDpvJob(param);
        businessReportFeign.doInsureFailDpvJob(param);
        customerReportFeign.dnuJob(param);
        customerReportFeign.dnuCityJob(param);
        customerReportFeign.dauJob(param);
        customerReportFeign.dauTimeJob(param);
        customerReportFeign.dpvJob(param);
        customerReportFeign.duvJob(param);
        customerReportFeign.dauRangeJob(param);
        saleReportFeign.doInsureDetailsDayJob(param);
        saleReportFeign.doInsureCategoryJob(param);
        XxlJobHelper.handleSuccess("补全数据-成功");
    }

    /**
     * 日投保访页面量
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureDpvJob")
    public void doInsureDpvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureDpvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日投保访页面量-成功");
        }
        XxlJobHelper.handleFail("日投保访页面量-失败");
    }

    /**
     * 日投保用户访问数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureDuvJob")
    void doInsureDuvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureDuvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日投保用户访问数-成功");
        }
        XxlJobHelper.handleFail("日投保用户访问数-是吧");
    }

    /**
     * 日保险分类访问页面量
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "categoryDpvJob")
    void categoryDpvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.categoryDpvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日保险分类访问页面量-成功");
        }
        XxlJobHelper.handleFail("日保险分类访问页面量-失败");
    }

    /**
     * 性别日投保用户访问数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureGenderDuvJob")
    void doInsureGenderDuvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureGenderDuvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("性别日投保用户访问数-成功");
        }
        XxlJobHelper.handleFail("性别日投保用户访问数-失败");
    }

    /**
     * 城市日投保用户访问数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureCityDuvJob")
    void doInsureCityDuvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureCityDuvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("城市日投保用户访问数-成功");
        }
        XxlJobHelper.handleFail("城市日投保用户访问数-失败");
    }

    /**
     * 投保转换率
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureConversionDpvJob")
    void doInsureConversionDpvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureConversionDpvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("城市日投保用户访问数-成功");
        }
        XxlJobHelper.handleFail("城市日投保用户访问数-失败");
    }

    /**
     * 日投保访问失败页面量
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureFailDpvJob")
    void doInsureFailDpvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = businessReportFeign.doInsureFailDpvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日投保访问失败页面量-成功");
        }
        XxlJobHelper.handleFail("日投保访问失败页面量-失败");
    }

    /**
     * 日新增用户数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dnuJob")
    void dnuJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dnuJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日新增用户数-成功");
        }
        XxlJobHelper.handleFail("日新增用户数-失败");
    }

    /**
     * 日新增注册用户归属城市
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dnuCityJob")
    void dnuCityJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dnuCityJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日新增注册用户归属城市-成功");
        }
        XxlJobHelper.handleFail("日新增注册用户归属城市-失败");
    }

    /**
     * 用户日活跃数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dauJob")
    void dauJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dauJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日新增注册用户归属城市-成功");
        }
        XxlJobHelper.handleFail("日新增注册用户归属城市-失败");
    }

    /**
     * 用户每时活跃数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dauTimeJob")
    void dauTimeJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dauTimeJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日新增注册用户归属城市-成功");
        }
        XxlJobHelper.handleFail("日新增注册用户归属城市-失败");
    }

    /**
     * 日访问量
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dpvJob")
    void dpvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dpvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日访问量-成功");
        }
        XxlJobHelper.handleFail("日访问量-失败");
    }

    /**
     * 日用户访问数
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "duvJob")
    void duvJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.duvJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日访问量-成功");
        }
        XxlJobHelper.handleFail("日访问量-失败");
    }

    /**
     * 用户日活跃数范围
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "dauRangeJob")
    void dauRangeJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = customerReportFeign.dauRangeJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("用户日活跃数范围-成功");
        }
        XxlJobHelper.handleFail("用户日活跃数范围-失败");
    }

    /**
     * 日投保额度明细
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureDetailsDayJob")
    void doInsureDetailsDayJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = saleReportFeign.doInsureDetailsDayJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日投保额度明细-成功");
        }
        XxlJobHelper.handleFail("日投保额度明细-失败");
    }

    /**
     * 日投保分类明细
     * @param param 统计时间
     * @return 是否执行成功
     */
    @XxlJob(value = "doInsureCategoryJob")
    void doInsureCategoryJob(String param){
        if (EmptyUtil.isNullOrEmpty(param)){
            param = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean flag = saleReportFeign.doInsureCategoryJob(param);
        if (flag){
            XxlJobHelper.handleSuccess("日投保分类明细-成功");
        }
        XxlJobHelper.handleFail("日投保分类明细-失败");
    }
}
