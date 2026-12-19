package com.itxinfei.insurance.dict.hystrix;

import com.itxinfei.insurance.dict.feign.PlacesFeign;
import com.itxinfei.insurance.framework.commons.dto.dict.PlacesVO;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @ClassName PlacesHystrix.java
 * @Description PlacesFeign的Hystrix
 */
@Component
public class PlacesHystrix implements PlacesFeign {

    @Override
    public List<PlacesVO> findPlacesVOListByParentId(Long parentId) {
        return null;
    }
}
