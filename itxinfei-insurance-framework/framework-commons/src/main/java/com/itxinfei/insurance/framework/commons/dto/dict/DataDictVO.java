package com.itxinfei.insurance.framework.commons.dto.dict;

import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：数据字典表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DataDictVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public DataDictVO(Long id, String dataState, String parentKey,
                       String dataKey, String dataValue, String discription) {
        super(id, dataState);
        this.parentKey = parentKey;
        this.dataKey = dataKey;
        this.dataValue = dataValue;
        this.discription = discription;
    }

        private String parentKey;

        private String dataKey;

        private String dataValue;

        private String discription;

}
