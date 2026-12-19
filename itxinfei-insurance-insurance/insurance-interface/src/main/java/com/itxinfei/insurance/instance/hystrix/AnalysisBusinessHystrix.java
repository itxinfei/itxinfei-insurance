package com.itxinfei.insurance.instance.hystrix;

import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisCustomerInsuranceDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisCustomerSexDTO;
import com.itxinfei.insurance.framework.commons.dto.analysis.AnalysisInsuranceTypeDTO;
import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.instance.feign.AnalysisBusinessFeign;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * AnalysisBusinessHystrix
 *
 * @describe: 业务部分统计分析
 * @date: 2022/12/28 10:10
 */
@Component
public class AnalysisBusinessHystrix implements AnalysisBusinessFeign {

    @Override
    public AnalysisCustomerInsuranceDTO countCustomerInstance() {
        return null;
    }

    @Override
    public AnalysisCustomerSexDTO countWarrantySex() {
        return null;
    }

    @Override
    public List<AnalysisInsuranceTypeDTO> countCustomerInstanceType() {
        return null;
    }
}
