package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：疾病搜索记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_sick_search_record")
public class SickSearchRecord extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SickSearchRecord(Long id,String dataState,String content){
        super(id, dataState);
        this.content=content;
    }

        private String content;

}
