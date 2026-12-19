package com.itxinfei.insurance.task.job;

import com.itxinfei.insurance.file.feign.FileBusinessFeign;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @ClassName ClearFileHandlerJob.java
 * @Description 清理垃圾文件
 */
@Component
public class ClearFileHandlerJob {

    @Autowired
    FileBusinessFeign fileBusinessFeign;

    @XxlJob(value = "clear-file")
    public void execute(String param) {
        Boolean responseWrap = fileBusinessFeign.clearFile();
        if (responseWrap){
            XxlJobHelper.handleSuccess("计划任务：清理垃圾文件-成功");
        }
        XxlJobHelper.handleFail("计划任务：清理垃圾文件-失败");

    }
}
