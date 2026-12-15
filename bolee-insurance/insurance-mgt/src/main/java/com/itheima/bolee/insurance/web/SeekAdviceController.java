package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.dto.dict.DataDictVO;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.framework.commons.utils.SubjectContent;
import com.itheima.bolee.insurance.dto.*;
import com.itheima.bolee.insurance.rule.advice.AdviceHealthDTO;
import com.itheima.bolee.insurance.service.IInsuranceSievingService;
import com.itheima.bolee.insurance.service.ISickSearchRecordService;
import com.itheima.bolee.insurance.service.ISickService;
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