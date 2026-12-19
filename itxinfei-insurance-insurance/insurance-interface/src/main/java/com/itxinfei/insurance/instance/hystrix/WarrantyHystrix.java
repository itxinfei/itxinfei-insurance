package com.itxinfei.insurance.instance.hystrix;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisCustomerInsuranceDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisCustomerSexDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisInsuranceTypeDTO;
import com.itxinfei.insurance.instance.feign.AnalysisBusinessFeign;
import com.itxinfei.insurance.instance.feign.WarrantyFeign;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * WarrantyFeign
 */
@Component
public class WarrantyHystrix implements WarrantyFeign {

    @Override
    public Boolean cleanWarranty(String warrantyNo) {
        return null;
    }

    @Override
    public Boolean periodicPay() {
        return null;
    }

    @Override
    public Boolean syncPayment(String orderNo, String tradeState) {
        return null;
    }

}
