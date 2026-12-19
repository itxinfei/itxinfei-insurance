package com.itxinfei.insurance.dict.feign;

import com.itxinfei.insurance.dict.service.IPlacesService;
import com.itxinfei.insurance.framework.commons.dto.dict.PlacesVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName PlacesFeignController.java
 * @Description 地区controller
 */
@RestController
@RequestMapping("places-fgign")
public class PlacesFeignController {

    @Autowired
    IPlacesService placesService;

    /**
     * @Description 保存字典数据
     * @return
     */
    @PostMapping("{parentId}")
            public List<PlacesVO> findPlacesVOListByParentId(@PathVariable("parentId") Long parentId) {
        return placesService.findPlacesVOListByParentId(parentId);
    }
}
