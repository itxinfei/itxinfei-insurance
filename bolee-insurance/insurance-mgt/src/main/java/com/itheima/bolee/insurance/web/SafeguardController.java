package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.SafeguardVO;
import com.itheima.bolee.insurance.service.ISafeguardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保障项响应接口
 */
@Slf4j
@RestController
@RequestMapping("safeguard")
public class SafeguardController {

    @Autowired
    ISafeguardService safeguardService;

    /***
     * @description 多条件查询保障项分页
     * @param safeguardVO 保障项VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<SafeguardVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"safeguardVO.dataState","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<Page<SafeguardVO>> findSafeguardVOPage(
                                    @RequestBody SafeguardVO safeguardVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<SafeguardVO> safeguardVOPage = safeguardService.findPage(safeguardVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(safeguardVOPage);
    }

    /**
     * @Description 保存保障项
     * @param safeguardVO 保障项VO对象
     * @return SafeguardVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"safeguardVO.dataState","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<SafeguardVO> createSafeguard(@RequestBody SafeguardVO safeguardVO) {
        SafeguardVO safeguardVOResult = safeguardService.save(safeguardVO);
        return ResponseResultBuild.successBuild(safeguardVOResult);
    }

    /**
     * @Description 修改保障项
     * @param safeguardVO 保障项VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"safeguardVO.id","safeguardVO.dataState","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<Boolean> updateSafeguard(@RequestBody SafeguardVO safeguardVO) {
        Boolean flag = safeguardService.update(safeguardVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除保障项
     * @param safeguardVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"safeguardVO.checkedIds"})
    public ResponseResult<Boolean> deleteSafeguard(@RequestBody SafeguardVO safeguardVO) {
        Boolean flag = safeguardService.delete(safeguardVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保障项列表
     * @param safeguardVO 保障项VO对象
     * @return List<SafeguardVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"safeguardVO.dataState","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<List<SafeguardVO>> safeguardList(@RequestBody SafeguardVO safeguardVO) {
        List<SafeguardVO> safeguardVOList = safeguardService.findList(safeguardVO);
        return ResponseResultBuild.successBuild(safeguardVOList);
    }

    /***
     * @description 按safeguardKey查询SafeguardVO
     * @param safeguardKey 保障项key
     * @return SafeguardVO
     */
    @PostMapping("safeguard-key/{safeguardKey}")
            public ResponseResult<SafeguardVO> findBySafeguardKey(@PathVariable("safeguardKey") String safeguardKey) {
        SafeguardVO safeguardVO = safeguardService.findBySafeguardKey(safeguardKey);
        return ResponseResultBuild.successBuild(safeguardVO);
    }

}
