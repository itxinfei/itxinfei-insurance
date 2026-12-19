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
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
/**
 * @Description：客户宠物
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerPetVO extends BaseVO {

    @Builder
    public CustomerPetVO(Long id,String dataState,List<FileVO> fileVOs,String customerId,String petType,Date birthday,String sex,String sterilization){
        super(id, dataState);
        this.customerId=customerId;
        this.petType=petType;
        this.birthday=birthday;
        this.sex=sex;
        this.sterilization=sterilization;
        this.fileVOs=fileVOs;
    }

        private String customerId;

        private String petType;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date birthday;

        private String sex;

        private String sterilization;

        private List<FileVO> fileVOs;

        private String[] checkedIds;
}
