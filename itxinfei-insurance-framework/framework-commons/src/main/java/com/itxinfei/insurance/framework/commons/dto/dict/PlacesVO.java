package com.itxinfei.insurance.framework.commons.dto.dict;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：地方表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PlacesVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public PlacesVO(Long id, String dataState, Long parentId, String cityName) {
        super(id, dataState);
        this.parentId = parentId;
        this.cityName = cityName;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long parentId;

        private String cityName;

}
