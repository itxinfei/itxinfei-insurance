package com.itxinfei.insurance.file.fegin;

import com.itxinfei.insurance.file.service.IFileService;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName FileUpLoadController.java
 * @Description 文件下载接口
 */
@RestController
@RequestMapping("file-feign")
@Slf4j
public class FileDownLoadFeignController {

    @Autowired
    IFileService fileService;

    /***
     * @description 文件下载-简单下载-图片base64Image方式展示
     * @param fileId 上传对象
     * @return: com.itxinfei.travel.req.FileVo
     */
    @PostMapping(value = "down-load/{fileId}")
            public FileVO downLoad(@PathVariable("fileId") Long fileId){
        FileVO fileVO = fileService.downLoad(fileId);
        return fileVO;
    }

}
