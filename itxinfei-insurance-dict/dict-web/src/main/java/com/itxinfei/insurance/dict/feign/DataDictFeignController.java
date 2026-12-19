package com.itxinfei.insurance.dict.feign;

import com.itxinfei.insurance.dict.service.IDataDictService;
import com.itxinfei.insurance.framework.commons.dto.dict.DataDictVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName DataDictController.java
 * @Description 数字字典controller
 */
@Slf4j
@RestController
@RequestMapping("data-dict-feign")
public class DataDictFeignController {

    @Autowired
    IDataDictService dataDictService;

    /**
     * @Description 父项键查询
     * @return List<DataDictVO>
     */
    @PostMapping("parent-key/{parentKey}")
            List<DataDictVO> findDataDictVOByParentKey(@PathVariable("parentKey") String parentKey) {
        return dataDictService.findDataDictVOByParentKey(parentKey);
    }

    /**
     * @Description 子项键查询
     * @return DataDictVO
     */
    @PostMapping("data-key/{dataKey}")
            DataDictVO findDataDictVOByDataKey(@PathVariable("dataKey")String dataKey){
        return dataDictService.findDataDictVOByDataKey(dataKey);
    }

}

