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
 * @Description：搜索记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SearchRecordVO extends BaseVO {

    @Builder
    public SearchRecordVO(Long id,String dataState,String content,Long createBy){
        super(id, dataState);
        this.content=content;
        setCreateBy(createBy);
    }

        private String content;

        private String[] checkedIds;
}
