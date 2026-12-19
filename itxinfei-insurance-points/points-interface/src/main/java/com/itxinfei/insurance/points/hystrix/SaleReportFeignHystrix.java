package com.itxinfei.insurance.points.hystrix;

import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.points.feign.BusinessLogFeign;

/**
 * @ClassName SaleReportFeignHystrix.java
 * @Description TODO
 */
public class SaleReportFeignHystrix implements BusinessLogFeign {

    @Override
    public Boolean createBusinessLog(LogBusinessVO logBusinessVO) {
        return null;
    }
}
