package com.itxinfei.insurance.instance.hystrix;

import com.itxinfei.insurance.framework.commons.dto.analysis.InsureCategoryDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.SaleReportDTO;
import com.itxinfei.insurance.instance.feign.SaleReportFeign;

import java.util.List;

/**
 * @ClassName SaleReportFeignHystrix.java
 * @Description TODO
 */
public class SaleReportHystrix implements SaleReportFeign {

    @Override
    public SaleReportDTO doInsureDetailDay(String reportTime) {
        return null;
    }

    @Override
    public List<InsureCategoryDTO> doInsureCategory(String reportTime) {
        return null;
    }
}
