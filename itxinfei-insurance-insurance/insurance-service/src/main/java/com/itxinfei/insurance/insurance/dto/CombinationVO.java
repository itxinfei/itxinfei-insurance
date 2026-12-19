package com.itxinfei.insurance.insurance.dto;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
/**
 * @Description：组合方案
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CombinationVO extends BaseVO {

    @Builder
    public CombinationVO(Long id, String dataState, String combinationName, String riskAnalysis, String riskScenario, List<FileVO> fileVOs, String[] checkedIds, CombinationVO combination, List<InsuranceVO> insuranceList, String totalMoney) {
        super(id, dataState);
        this.combinationName = combinationName;
        this.riskAnalysis = riskAnalysis;
        this.riskScenario = riskScenario;
        this.fileVOs = fileVOs;
        this.checkedIds = checkedIds;
        this.combination = combination;
        this.insuranceList = insuranceList;
        this.totalMoney = totalMoney;
    }

        private String combinationName;

        private String riskAnalysis;

        private String riskScenario;

        private List<FileVO> fileVOs;

        private String[] checkedIds;

        private CombinationVO combination;

        private List<InsuranceVO> insuranceList;

        private String totalMoney;

        private String[] checkIds;
}
