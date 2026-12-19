package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.*;
import com.itxinfei.insurance.insurance.service.IBrowsingHistoryService;
import com.itxinfei.insurance.insurance.service.ISearchRecordService;
import com.itxinfei.insurance.insurance.service.ISelfSelectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName AppSelfSelectionController.java
 * @Description 自选
 */
@Slf4j
@RestController
@RequestMapping("app-self-selection")
public class AppSelfSelectionController {

    @Autowired
    private ISelfSelectionService selfSelectionService;

    @Autowired
    private IBrowsingHistoryService browsingHistoryService;

    @Autowired
    private ISearchRecordService searchRecordService;

    /***
     * @description 添加自选
     * @param selfSelectionVO
     * @return
     */
    @PostMapping("selection-insure")
        public ResponseResult<SelfSelectionVO> selfSelectionInsuer(@RequestBody SelfSelectionVO selfSelectionVO){
        SelfSelectionVO res = selfSelectionService.save(selfSelectionVO);
        return ResponseResultBuild.successBuild(res);
    }

    /***
     * @description 删除自选
     * @param selfSelectionVO
     * @return
     */
    @DeleteMapping("selection-insure")
        public ResponseResult<Boolean> delSelectionInsuer(@RequestBody SelfSelectionVO selfSelectionVO){
        Boolean flag = selfSelectionService.delete(selfSelectionVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 我的自选
     * @return
     */
    @PostMapping("find-self-selection-insure")
        public ResponseResult<List<InsuranceTypeInfoVO>> findSelfSelectionInsure(){
        List<InsuranceTypeInfoVO> res = selfSelectionService.findMySelection(SubjectContent.getUserVO());
        return ResponseResultBuild.successBuild(res);
    }

    /***
     * @description 最近浏览
     * @return
     */
    @PostMapping("find-history")
        public ResponseResult<List<InsuranceVO>> findMyHistory(){
        UserVO userVO = SubjectContent.getUserVO();
        List<InsuranceVO> res = searchRecordService.findMyHistory(userVO);
        return ResponseResultBuild.successBuild(res);
    }
}
