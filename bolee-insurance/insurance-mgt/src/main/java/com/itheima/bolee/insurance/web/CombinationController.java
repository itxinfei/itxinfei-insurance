package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.CombinationVO;
import com.itheima.bolee.insurance.service.ICombinationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：组合方案响应接口
 */
@Slf4j
@RestController
@RequestMapping("combination")
public class CombinationController {

    @Autowired
    ICombinationService combinationService;

    /***
     * @description 多条件查询组合方案分页
     * @param combinationVO 组合方案VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CombinationVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"combinationVO.combinationName","combinationVO.riskAnalysis","combinationVO.riskScenarioJson"})
    public ResponseResult<Page<CombinationVO>> findCombinationVOPage(
                                    @RequestBody CombinationVO combinationVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<CombinationVO> combinationVOPage = combinationService.findPage(combinationVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(combinationVOPage);
    }

    /**
     * @Description 保存组合方案
     * @param combinationVO 组合方案VO对象
     * @return CombinationVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"combinationVO.dataState","combinationVO.combinationName","combinationVO.riskAnalysis","combinationVO.riskScenarioJson"})
    public ResponseResult<CombinationVO> createCombination(@RequestBody CombinationVO combinationVO) {
        CombinationVO combinationVOResult = combinationService.save(combinationVO);
        return ResponseResultBuild.successBuild(combinationVOResult);
    }

    /**
     * @Description 修改组合方案
     * @param combinationVO 组合方案VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"combinationVO.id","combinationVO.dataState","combinationVO.combinationName","combinationVO.riskAnalysis","combinationVO.riskScenarioJson"})
    public ResponseResult<Boolean> updateCombination(@RequestBody CombinationVO combinationVO) {
        Boolean flag = combinationService.update(combinationVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除组合方案
     * @param combinationVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"combinationVO.checkedIds"})
    public ResponseResult<Boolean> deleteCombination(@RequestBody CombinationVO combinationVO) {
        Boolean flag = combinationService.delete(combinationVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询组合方案列表
     * @param combinationVO 组合方案VO对象
     * @return List<CombinationVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"combinationVO.combinationName","combinationVO.riskAnalysis","combinationVO.riskScenarioJson"})
    public ResponseResult<List<CombinationVO>> combinationList(@RequestBody CombinationVO combinationVO) {
        List<CombinationVO> combinationVOList = combinationService.findList(combinationVO);
        return ResponseResultBuild.successBuild(combinationVOList);
    }

}
