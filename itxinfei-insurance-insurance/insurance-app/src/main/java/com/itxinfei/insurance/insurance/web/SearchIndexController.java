package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.constant.basic.SuperConstant;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.InsuranceVO;
import com.itxinfei.insurance.insurance.dto.SearchRecordVO;
import com.itxinfei.insurance.insurance.service.IInsuranceService;
import com.itxinfei.insurance.insurance.service.IInsuranceTopService;
import com.itxinfei.insurance.insurance.service.ISearchRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName SearchIndexController.java
 * @Description 搜索提示框首页
 */
@Slf4j
@RestController
@RequestMapping("search-index")
public class SearchIndexController {

    @Autowired
    private ISearchRecordService searchRecordService;

    @Autowired
    private IInsuranceTopService insuranceTopService;

    @Autowired
    private IInsuranceService insuranceService;

    /**
     * 搜索历史-->tab_search_record-->SubjectContent[当前登录人]
     * 只查询前5条记录
     */
    @PostMapping("find-search-record")
        public ResponseResult<List<SearchRecordVO>> findSearchRecord() {
        SearchRecordVO searchVO = SearchRecordVO.builder().
                createBy(SubjectContent.getUserVO().getId()).
                dataState(SuperConstant.DATA_STATE_0).
                build();
        List<SearchRecordVO> records = searchRecordService.findPage(searchVO, 0, 6).getRecords();
        return ResponseResultBuild.successBuild(records);
    }

    /**
     * 搜索历史-->tab_search_record-->SubjectContent[当前登录人]
     * 只查询前5条记录
     */
    @PostMapping("clean-search-record")
        public ResponseResult<Boolean> cleanSearchRecord() {
        return ResponseResultBuild.successBuild(searchRecordService.cleanSearchRecord());
    }

    /**
     * 热搜榜-->tab_search_record
     */
    @PostMapping("/find-hot-search-record")
        public ResponseResult<List<SearchRecordVO>> findHotSearchRecord() {
        List<SearchRecordVO> records = searchRecordService.tindTopRecord(10);
        return ResponseResultBuild.successBuild(records);
    }

    /**
     * 人气保险-->tab_insurance_top
     */
    @PostMapping("find-popular-top-insurance")
        public ResponseResult<List<InsuranceVO>> findPopularTopInsurance() {
        //默认条数
        Integer defaultNum = 3;
        //30天内有效数据
        Integer dateLimit = 30;
        //获取人气保险
        List<InsuranceVO> topInsurance = insuranceTopService.findTopInsurance(defaultNum, dateLimit);
        return ResponseResultBuild.successBuild(topInsurance);
    }

    /***
     * @description 搜索保险
     * @param insuranceVO 保险名称
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CategoryCoefficentVO>
     */
    @PostMapping("find-search-insure/{pageNum}/{pageSize}")
            public ResponseResult<Page<InsuranceVO>> findSearchInsure(
            @RequestBody InsuranceVO insuranceVO,
            @PathVariable("pageNum") int pageNum,
            @PathVariable("pageSize") int pageSize) {
        Page<InsuranceVO> insurePageVO = insuranceService.findPage(insuranceVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(insurePageVO);
    }
}
