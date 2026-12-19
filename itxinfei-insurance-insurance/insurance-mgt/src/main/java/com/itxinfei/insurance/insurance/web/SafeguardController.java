package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.SafeguardVO;
import com.itxinfei.insurance.insurance.service.ISafeguardService;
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
