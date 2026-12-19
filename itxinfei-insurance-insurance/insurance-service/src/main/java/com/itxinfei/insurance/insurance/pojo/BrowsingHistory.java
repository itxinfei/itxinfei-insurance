package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：浏览记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_browsing_history")
public class BrowsingHistory extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public BrowsingHistory(Long id,String dataState,Long insuranceId,Integer sortNo){
        super(id, dataState);
        this.insuranceId=insuranceId;
        this.sortNo=sortNo;
    }

        private Long insuranceId;

        private Integer sortNo;

}
