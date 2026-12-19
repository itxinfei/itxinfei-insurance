package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_banner")
public class Banner extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public Banner(String bannerType,Long id,String dataState,Integer sortNo,String url){
        super(id, dataState);
        this.sortNo=sortNo;
        this.url=url;
        this.bannerType=bannerType;
    }

        private Integer sortNo;

        private String url;

        private String bannerType;
}
