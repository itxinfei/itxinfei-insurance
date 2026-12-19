package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.dict.DataDictVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.*;
import com.itxinfei.insurance.insurance.rule.advice.AdviceHealthDTO;
import com.itxinfei.insurance.insurance.service.IInsuranceSievingService;
import com.itxinfei.insurance.insurance.service.ISickSearchRecordService;
import com.itxinfei.insurance.insurance.service.ISickService;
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
    private IInsuranceSievingService insuranceSievingService;

    /**
     * @description 分页查询保险问卷
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<InsuranceSievingVO>> findInsuranceSievingPage(
            @RequestBody InsuranceSievingVO insuranceSievingVO,
            @PathVariable("pageNum") int pageNum,
            @PathVariable("pageSize") int pageSize) {
        Page<InsuranceSievingVO> page = insuranceSievingService.findPage(insuranceSievingVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(page);
    }

}