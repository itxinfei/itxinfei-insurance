package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：分类保障项
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_category_safeguard")
public class CategorySafeguard extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public CategorySafeguard(String safeguardKeyName,Long id,String dataState,String categoryNo,String safeguardKey,Integer sortNo,String remake){
        super(id, dataState);
        this.categoryNo=categoryNo;
        this.safeguardKey=safeguardKey;
        this.safeguardKeyName=safeguardKeyName;
        this.sortNo=sortNo;
        this.remake=remake;
    }

        private String categoryNo;

        private String safeguardKey;

        private String safeguardKeyName;

        private Integer sortNo;

        private String remake;

}
