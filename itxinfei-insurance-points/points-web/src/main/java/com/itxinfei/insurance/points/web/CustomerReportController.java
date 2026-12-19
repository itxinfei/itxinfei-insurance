package com.itxinfei.insurance.points.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.enums.basic.BaseEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.points.service.ICustomerReportService;
import com.itxinfei.insurance.points.vo.analysis.DauTimeVO;
import com.itxinfei.insurance.points.vo.analysis.DauVO;
import com.itxinfei.insurance.points.vo.analysis.DnuVO;
import com.itxinfei.insurance.points.vo.table.LineChartsVO;
import com.itxinfei.insurance.points.vo.table.PiChartsVO;
import com.itxinfei.insurance.points.vo.table.StackingChartsVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName CustomerReportFeignController.java
 * @Description 用户统计
 */
@Slf4j
@RestController
@RequestMapping("customer-report")
public class CustomerReportController {

    @Autowired
    ICustomerReportService customerReportService;

    /**
     * 数据展示：30日|每日新增用户数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DnuVO
     */
    @PostMapping("dnu/{startTime}/{endTime}")
            public ResponseResult<DnuVO> dnu(@PathVariable("startTime") String startTime, @PathVariable("endTime") String endTime) {
        DnuVO dnuVO = customerReportService.dnu(startTime,endTime);
        return ResponseResultBuild.successBuild(dnuVO);
    }

    /**
     * 数据展示：新增注册用户城市分布
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DnuVO
     */
    @PostMapping("dnu-city/{startTime}/{endTime}")
            public ResponseResult<List<PiChartsVO>> dnuCity(@PathVariable("startTime") String startTime, @PathVariable("endTime") String endTime) {
        List<PiChartsVO> piChartsVOs = customerReportService.dnuCity(startTime,endTime);
        return ResponseResultBuild.successBuild(piChartsVOs);
    }

    /**
     * 数据展示：30日|活跃用户数趋势
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DauVO
     */
    @PostMapping("dau/{startTime}/{endTime}")
            public ResponseResult<DauVO> dau(@PathVariable("startTime") String startTime, @PathVariable("endTime") String endTime) {
        DauVO dauVO = customerReportService.dau(startTime,endTime);
        return ResponseResultBuild.successBuild(dauVO);
    }

    /**
     * 数据展示：30日|新老活跃用户结构
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DauVO
     */
    @PostMapping("new-old-dau/{startTime}/{endTime}")
            public ResponseResult<StackingChartsVO> newOldDau(@PathVariable("startTime") String startTime, @PathVariable("endTime") String endTime) {
        StackingChartsVO stackingChartsVO = customerReportService.newOldDau(startTime,endTime);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,stackingChartsVO);
    }

    /**
     * 数据展示：30日|每天活跃次数分布
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DauVO
     */
    @PostMapping("dau-range/{startTime}/{endTime}")
            public ResponseResult<LineChartsVO> dauRange(@PathVariable("startTime") String startTime, @PathVariable("endTime") String endTime) {
        LineChartsVO lineChartsVO = customerReportService.dauRange(startTime,endTime);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,lineChartsVO);
    }

    /**
     * 数据展示：7日|活跃时段分布
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return DauVO
     */
    @PostMapping("dau-time/{startTime}/{endTime}")
            public ResponseResult<DauTimeVO> dauTime(@PathVariable("startTime") String startTime,@PathVariable("endTime") String endTime) {
        DauTimeVO dauTimeVO = customerReportService.dauTime(startTime,endTime);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,dauTimeVO);
    }
}
