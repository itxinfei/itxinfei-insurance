package com.itxinfei.insurance.insurance.web;

import com.alibaba.nacos.common.utils.MD5Utils;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.dict.DataDictVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.*;
import com.itxinfei.insurance.insurance.rule.advice.AdviceHealthDTO;
import com.itxinfei.insurance.insurance.service.DataExportService;
import com.itxinfei.insurance.insurance.service.IRuleService;
import com.itxinfei.insurance.insurance.service.ISickSearchRecordService;
import com.itxinfei.insurance.insurance.service.ISickService;
import com.itxinfei.insurance.insurance.service.impl.SickServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName SeekAdviceController.java
 * @Description 健康咨询
 */
@Slf4j
@RestController
@RequestMapping("seek-advice")
public class SeekAdviceController {

    @Autowired
    private ISickService sickService;

    @Autowired
    private ISickSearchRecordService sickSearchRecordService;

    /**
     * @description 医疗重疾类保险 健康咨询
     */
    @PostMapping("sick-type")
        public ResponseResult<List<DataDictVO>> findSickType() {
        return ResponseResultBuild.successBuild(sickService.findSickType());
    }

    /**
     * @description 疾病添加
     */
        @PostMapping("sick-add")
    public ResponseResult<SickVO> saveSick(@RequestBody SickVO sickVO) {
        return ResponseResultBuild.successBuild(sickService.save(sickVO));
    }

    /**
     * @description 疾病搜索
     */
        @PostMapping("sick-search")
    public ResponseResult<List<SickVO>> searchSick(@RequestBody SickVO sickVO) {
        return ResponseResultBuild.successBuild(sickService.searchSick(sickVO.getSickKeyName(), SubjectContent.getUserVO()));
    }

    /**
     * @description 热搜榜
     * 默认查询30天内搜索次数最多的疾病
     */
        @PostMapping("hot-sick-list")
    public ResponseResult<List<SickVO>> hotSickList() {
        return ResponseResultBuild.successBuild(sickSearchRecordService.hotSickList());
    }
    /**
     * @description 常见疾病
     * 默认查询30天内搜索次数最多的疾病
     */
        @PostMapping("common-diseases")
    public ResponseResult<List<SickVO>> commonDiseases() {
        return ResponseResultBuild.successBuild(sickService.commonDiseases());
    }

    /**
     * @description 医疗重疾类保险 健康咨询
     */
    @PostMapping("seek-advice-from-health")
            public ResponseResult<QuestionTemplateVO> seekAdviceHealth(@RequestBody SeekAdviceVO seekAdviceVO) {

        return ResponseResultBuild.successBuild(sickService.seekAdviceHealth(seekAdviceVO));
    }

    /**
     * @description 提交问卷选项
     */
    @PostMapping("submit-question-choose")
        public ResponseResult<AdviceHealthDTO> submitQuestionChoose(@RequestBody AdviceHealthDTO healthTemplate) {
        return ResponseResultBuild.successBuild(sickService.submitQuestionChoose(healthTemplate));
    }

    //=====================疾病数据导入=====================

    @Autowired
    private DataExportService dataExportService;

    /**
     * @description 提交问卷选项
     */
    @PostMapping("data-input")
    public ResponseResult dataInport() {
        return ResponseResultBuild.successBuild(dataExportService.dataInport());
    }

    /**
     * @description 数据修改
     */
    @PostMapping("data-update")
    public ResponseResult dataUpdate() {
        return ResponseResultBuild.successBuild(dataExportService.dataUpdate());
    }
}