package com.itheima.bolee.dict.feign;

import com.itheima.bolee.dict.service.IPlacesService;
import com.itheima.bolee.framework.commons.dto.dict.PlacesVO;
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
