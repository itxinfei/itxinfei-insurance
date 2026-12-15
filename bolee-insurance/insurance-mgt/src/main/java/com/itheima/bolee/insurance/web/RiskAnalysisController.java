package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.RiskAnalysisVO;
import com.itheima.bolee.insurance.service.IRiskAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：风险类目响应接口
 */
@Slf4j
@RestController
@RequestMapping("risk-analysis")
public class RiskAnalysisController {

    @Autowired
    IRiskAnalysisService riskAnalysisService;

    /***
     * @description 多条件查询风险类目分页
     * @param riskAnalysisVO 风险类目VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<RiskAnalysisVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"riskAnalysisVO.insuranceId","riskAnalysisVO.assessmentKey","riskAnalysisVO.assessmentKeyName","riskAnalysisVO.assessmentVal","riskAnalysisVO.assessmentType","riskAnalysisVO.sortNo","riskAnalysisVO.remake"})
    public ResponseResult<Page<RiskAnalysisVO>> findRiskAnalysisVOPage(
                                    @RequestBody RiskAnalysisVO riskAnalysisVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<RiskAnalysisVO> riskAnalysisVOPage = riskAnalysisService.findPage(riskAnalysisVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(riskAnalysisVOPage);
    }

    /**
     * @Description 保存风险类目
     * @param riskAnalysisVO 风险类目VO对象
     * @return RiskAnalysisVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"riskAnalysisVO.dataState","riskAnalysisVO.insuranceId","riskAnalysisVO.assessmentKey","riskAnalysisVO.assessmentKeyName","riskAnalysisVO.assessmentVal","riskAnalysisVO.assessmentType","riskAnalysisVO.sortNo","riskAnalysisVO.remake"})
    public ResponseResult<RiskAnalysisVO> createRiskAnalysis(@RequestBody RiskAnalysisVO riskAnalysisVO) {
        RiskAnalysisVO riskAnalysisVOResult = riskAnalysisService.save(riskAnalysisVO);
        return ResponseResultBuild.successBuild(riskAnalysisVOResult);
    }

    /**
     * @Description 修改风险类目
     * @param riskAnalysisVO 风险类目VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"riskAnalysisVO.id","riskAnalysisVO.dataState","riskAnalysisVO.insuranceId","riskAnalysisVO.assessmentKey","riskAnalysisVO.assessmentKeyName","riskAnalysisVO.assessmentVal","riskAnalysisVO.assessmentType","riskAnalysisVO.sortNo","riskAnalysisVO.remake"})
    public ResponseResult<Boolean> updateRiskAnalysis(@RequestBody RiskAnalysisVO riskAnalysisVO) {
        Boolean flag = riskAnalysisService.update(riskAnalysisVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除风险类目
     * @param riskAnalysisVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"riskAnalysisVO.checkedIds"})
    public ResponseResult<Boolean> deleteRiskAnalysis(@RequestBody RiskAnalysisVO riskAnalysisVO) {
        Boolean flag = riskAnalysisService.delete(riskAnalysisVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询风险类目列表
     * @param riskAnalysisVO 风险类目VO对象
     * @return List<RiskAnalysisVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"riskAnalysisVO.insuranceId","riskAnalysisVO.assessmentKey","riskAnalysisVO.assessmentKeyName","riskAnalysisVO.assessmentVal","riskAnalysisVO.assessmentType","riskAnalysisVO.sortNo","riskAnalysisVO.remake"})
    public ResponseResult<List<RiskAnalysisVO>> riskAnalysisList(@RequestBody RiskAnalysisVO riskAnalysisVO) {
        List<RiskAnalysisVO> riskAnalysisVOList = riskAnalysisService.findList(riskAnalysisVO);
        return ResponseResultBuild.successBuild(riskAnalysisVOList);
    }

}