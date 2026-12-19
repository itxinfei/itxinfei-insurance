package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * @Description：企业账号管理
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CompanyVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public CompanyVO(Long id, String dataState, String companyNo, String companName, String registeredNo, String province, String area, String city, String address, String status, LocalDateTime expireTime, String webSite, String appSite, String email, String tel, String leaderMobile, String leaderName, List<AuthChannelVO> authChannelVOs,Long[] checkIds) {
        super(id, dataState);
        this.companyNo = companyNo;
        this.companName = companName;
        this.registeredNo = registeredNo;
        this.province = province;
        this.area = area;
        this.city = city;
        this.address = address;
        this.status = status;
        this.expireTime = expireTime;
        this.webSite = webSite;
        this.appSite = appSite;
        this.email = email;
        this.tel = tel;
        this.leaderMobile = leaderMobile;
        this.leaderName = leaderName;
        this.authChannelVOs = authChannelVOs;
        this.checkIds = checkIds;
    }

        private String companyNo;

        private String companName;

        private String registeredNo;

        private String province;

        private String area;

        private String city;

        private String address;

        private String status;

        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")//set
    private LocalDateTime expireTime;

        private String webSite;

        private String appSite;

        private String email;

        private String tel;

        private String leaderMobile;

        private String leaderName;

        private List<AuthChannelVO> authChannelVOs;

        private Long[] checkIds;

}
