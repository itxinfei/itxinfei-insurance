package com.itheima.bolee.file.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.file.service.IFileService;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.dto.file.FileVO;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName FileController.java
 * @Description 附件展示维护controller
 */
@RestController
@RequestMapping("file")
@Slf4j
public class FileBusinessController {

    @Autowired
    IFileService fileService;

    /***
     * @description 附件分页列表
     * @param fileVO 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<FileVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters ={"fileVO.businessType","","fileVO.pathUrl",
            "fileVO.dataState","fileVO.status"} )
    public ResponseResult<Page<FileVO>> findFileVOPage(
        @RequestBody FileVO fileVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        //查询附件分页信息
        Page<FileVO> fileVOPage = fileService.findFileVOPage(fileVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(fileVOPage);
    }

    /**
     * @Description 移除业务原图片，并批量绑定新的图片到业务上
     * @param  fileVOs 附件对象
     * @return
     */
    @PutMapping(value = "replace-bind-batch-file")
            public ResponseResult<Boolean> replaceBindBatchFile(@RequestBody List<FileVO> fileVOs){
        Boolean flag = fileService.replaceBindBatchFile(fileVOs);
        return ResponseResultBuild.successBuild(flag);
    }
}

