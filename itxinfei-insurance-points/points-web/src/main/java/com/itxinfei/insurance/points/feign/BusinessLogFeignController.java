package com.itxinfei.insurance.points.feign;

import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.points.pojo.BusinessLog;
import com.itxinfei.insurance.points.service.IBusinessLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName BusinessReportFeignController.java
 * @Description 业务统计
 */
@Slf4j
@RestController
@RequestMapping("business-log-feign")
public class BusinessLogFeignController {

    @Autowired
    IBusinessLogService businessLogService;

    /**
     * 持久化：日志信息
     * @param logBusinessVO 日志对象
     * @return 是否执行成功
     */
    @PostMapping("create-business-log")
            public Boolean createBusinessLog(@RequestBody LogBusinessVO logBusinessVO) {
        return businessLogService.createBusinessLog(BeanConv.toBean(logBusinessVO, BusinessLog.class));
    }
}
