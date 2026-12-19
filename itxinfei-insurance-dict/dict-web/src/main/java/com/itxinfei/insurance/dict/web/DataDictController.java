package com.itxinfei.insurance.dict.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.dict.service.IDataDictService;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.dict.DataDictVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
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
@RequestMapping("data-dict")
public class DataDictController {

    @Autowired
    IDataDictService dataDictService;
    /***
     * @description 数据字典分页
     * @param dataDictVO 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<DataDictVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    ResponseResult<Page<DataDictVO>> findDataDictVOPage(
        @RequestBody DataDictVO dataDictVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<DataDictVO> dataDictVOPage = dataDictService.findDataDictVOPage(dataDictVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(dataDictVOPage);
    }

    /**
     * @Description 保存字典数据
     * @return
     */
    @PostMapping
    public ResponseResult<DataDictVO> saveDataDict(@RequestBody DataDictVO dataDictVO) {
        DataDictVO dataDictVOResult = dataDictService.saveDataDict(dataDictVO);
        return ResponseResultBuild.successBuild(dataDictVOResult);
    }

    /**
     * @Description 修改字典数据
     * @return
     */
    @PatchMapping
    public ResponseResult<DataDictVO> updateDataDict(@RequestBody DataDictVO dataDictVO) {
        DataDictVO dataDictVOResult = dataDictService.updateDataDict(dataDictVO);
        return ResponseResultBuild.successBuild(dataDictVOResult);
    }

    @PostMapping("data-state")
    ResponseResult<DataDictVO> updateDataDictEnableFlag(@RequestBody DataDictVO dataDictVO) {
        DataDictVO dataDictVOResult = dataDictService.updateDataDict(dataDictVO);
        return ResponseResultBuild.successBuild(dataDictVOResult);
    }

    /**
     * @Description 父项键查询
     * @return List<DataDictVO>
     */
    @PostMapping("parent-key/{parentKey}")
            ResponseResult<List<DataDictVO>> findDataDictVOByParentKey(@PathVariable("parentKey") String parentKey) {
        return ResponseResultBuild.successBuild(dataDictService.findDataDictVOByParentKey(parentKey));
    }

    /**
     * @Description 子项键查询
     * @return DataDictVO
     */
    @PostMapping("data-key/{dataKey}")
            ResponseResult<DataDictVO> findDataDictVOByDataKey(@PathVariable("dataKey")String dataKey){
        return ResponseResultBuild.successBuild(dataDictService.findDataDictVOByDataKey(dataKey));
    }

}

