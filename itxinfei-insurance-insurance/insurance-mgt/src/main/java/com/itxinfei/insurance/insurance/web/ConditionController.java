package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.ConditionVO;
import com.itxinfei.insurance.insurance.service.IConditionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：筛选项响应接口
 */
@Slf4j
@RestController
@RequestMapping("condition")
public class ConditionController {

    @Autowired
    IConditionService conditionService;

    /***
     * @description 多条件查询筛选项分页
     * @param conditionVO 筛选项VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<ConditionVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<ConditionVO>> findConditionVOPage(
                                    @RequestBody ConditionVO conditionVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<ConditionVO> conditionVOPage = conditionService.findPage(conditionVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(conditionVOPage);
    }

    /**
     * @Description 保存筛选项
     * @param conditionVO 筛选项VO对象
     * @return ConditionVO
     */
    @PutMapping
    public ResponseResult<ConditionVO> createCondition(@RequestBody ConditionVO conditionVO) {
        ConditionVO conditionVOResult = conditionService.save(conditionVO);
        return ResponseResultBuild.successBuild(conditionVOResult);
    }

    /**
     * @Description 修改筛选项
     * @param conditionVO 筛选项VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateCondition(@RequestBody ConditionVO conditionVO) {
        Boolean flag = conditionService.update(conditionVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除筛选项
     * @param conditionVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteCondition(@RequestBody ConditionVO conditionVO) {
        Boolean flag = conditionService.delete(conditionVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询筛选项列表
     * @param conditionVO 筛选项VO对象
     * @return List<ConditionVO>
     */
    @PostMapping("list")
    public ResponseResult<List<ConditionVO>> conditionList(@RequestBody ConditionVO conditionVO) {
        List<ConditionVO> conditionVOList = conditionService.findList(conditionVO);
        return ResponseResultBuild.successBuild(conditionVOList);
    }

}
