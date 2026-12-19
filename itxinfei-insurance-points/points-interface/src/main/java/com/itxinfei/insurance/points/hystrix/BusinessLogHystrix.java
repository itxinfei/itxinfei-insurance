package com.itxinfei.insurance.points.hystrix;

import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.points.feign.BusinessLogFeign;

/**
 * @ClassName BusinessLogHystrix.java
 * @Description TODO
 */
public class BusinessLogHystrix implements BusinessLogFeign {

    @Override
    public Boolean createBusinessLog(LogBusinessVO logBusinessVO) {
        return null;
    }
}
