package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：搜索记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_search_record")
public class SearchRecord extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public SearchRecord(Long id,String dataState,String content,Long createBy){
        super(id, dataState);
        super.setCreateBy(createBy);
        this.content=content;
    }

        private String content;

}
