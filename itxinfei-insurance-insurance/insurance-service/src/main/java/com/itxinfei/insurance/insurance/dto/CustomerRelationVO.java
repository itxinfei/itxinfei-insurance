package com.itxinfei.insurance.insurance.dto;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import com.itxinfei.insurance.insurance.validator.anno.IdentityCard;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description：客户关系表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerRelationVO extends BaseVO {

    @Builder
    public CustomerRelationVO(Long id, String dataState, List<FileVO> fileVOs, String relation, String name, String identityCard, String companyNo, Integer sortNo, String socialSecurity, Long customerId, Long createBy, String[] relations,String sex) {
        super(id, dataState);
        this.relation = relation;
        this.name = name;
        this.identityCard = identityCard;
        this.companyNo = companyNo;
        this.sortNo = sortNo;
        this.socialSecurity = socialSecurity;
        this.fileVOs = fileVOs;
        this.customerId = customerId;
        this.relations = relations;
        this.sex = sex;
        setCreateBy(createBy);
    }

    /**
     * 根据身份证号获取性别
     * @return
     */
    public String setSexByIdCard() {
        String idNumber = this.identityCard;
        if(StrUtil.isNotEmpty(idNumber)) {
            if (idNumber.length() == 18) {
                char genderChar = idNumber.charAt(16); // 18位身份证号的第17位
                int genderDigit = Character.getNumericValue(genderChar);
                if (genderDigit % 2 == 0) {
                    this.sex = "女";
                    return "女";
                } else {
                    this.sex = "男";
                    return "男";
                }
            } else if (idNumber.length() == 15) {
                char genderChar = idNumber.charAt(14); // 15位身份证号的最后一位
                int genderDigit = Character.getNumericValue(genderChar);
                if (genderDigit % 2 == 0) {
                    this.sex = "女";
                    return "女";
                } else {
                    this.sex = "男";
                    return "男";
                }
            } else {
                // 如果身份证号位数不是15位或18位，可以根据实际需求返回错误信息或其他处理方式
                this.sex = "无法确定性别";
                return "无法确定性别";
            }
        }else {
            // 如果身份证号位数不是15位或18位，可以根据实际需求返回错误信息或其他处理方式
            this.sex = "无法确定性别";
            return "无法确定性别";
        }
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long customerId;

        private String relation;

        private String name;

        @IdentityCard(message = "身份证号格式错误")
    private String identityCard;

        private String companyNo;

        private Integer sortNo;

        private String socialSecurity;

        private String cityNo;

        private BigDecimal income;

        private List<FileVO> fileVOs;

        private String[] checkedIds;

        private String[] relations;

        private String sex;

        private Integer age;
}
