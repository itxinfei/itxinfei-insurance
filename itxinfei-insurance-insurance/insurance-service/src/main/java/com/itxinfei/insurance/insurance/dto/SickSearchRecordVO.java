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
/**
 * @Description：疾病搜索记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SickSearchRecordVO extends BaseVO {

    @Builder
    public SickSearchRecordVO(Long id,String dataState,String content){
        super(id, dataState);
        this.content=content;
    }

        private String content;

        private String[] checkedIds;
}
