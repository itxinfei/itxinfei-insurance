package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.insurance.enums.RiskEnum;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import org.springframework.web.bind.annotation.RequestMapping;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.insurance.dto.RiskVO;
import com.itxinfei.insurance.insurance.service.IRiskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

/**
 * @Description：风险表响应接口
 */
@Slf4j
@RestController
@RequestMapping("risk")
public class RiskController {

    @Autowired
    IRiskService riskService;

    /***
     * @description 多条件查询风险表分页
     * @param riskVO 风险表VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<RiskVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<RiskVO>> findRiskVOPage(
                                    @RequestBody RiskVO riskVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<RiskVO> riskVOPage = riskService.findPage(riskVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(riskVOPage);
    }

    /**
     * @Description 保存风险表
     * @param riskVO 风险表VO对象
     * @return RiskVO
     */
    @PutMapping
    public ResponseResult<RiskVO> createRisk(@RequestBody RiskVO riskVO) {
        RiskVO riskVOResult = riskService.save(riskVO);
        return ResponseResultBuild.successBuild(riskVOResult);
    }

    /**
     * @Description 修改风险表
     * @param riskVO 风险表VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateRisk(@RequestBody RiskVO riskVO) {
        Boolean flag = riskService.update(riskVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除风险表
     * @param riskVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteRisk(@RequestBody RiskVO riskVO) {
        Boolean flag = riskService.delete(riskVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询风险表列表
     * @param riskVO 风险表VO对象
     * @return List<RiskVO>
     */
    @PostMapping("list")
    public ResponseResult<List<RiskVO>> riskList(@RequestBody RiskVO riskVO) {
        List<RiskVO> riskVOList = riskService.findList(riskVO);
        return ResponseResultBuild.successBuild(riskVOList);
    }

}
