package com.itxinfei.insurance.file.fegin;

import com.itxinfei.insurance.file.service.IFileService;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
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
@RequestMapping("file-feign")
@Slf4j
public class FileBusinessFeignController {

    @Autowired
    IFileService fileService;

    /**
     * @Description 业务绑定单个附件
     * @param  fileVO 附件对象
     * @return
     */
    @PostMapping(value = "bind-file")
            public FileVO bindFile(@RequestBody FileVO fileVO){
        return fileService.bindFile(fileVO);
    }

    /**
     * @Description 相同业务绑定多个附件
     * @param  fileVOs 相同业务的多个附件对象
     * @return
     */
    @PostMapping(value = "bind-batch-file")
            public List<FileVO> bindBatchFile(@RequestBody ArrayList<FileVO> fileVOs){
        return fileService.bindBatchFile(fileVOs);
    }

    /**
     * @Description 移除业务原图片，并绑定新的图片到业务上
     * @param  fileVO 附件对象
     * @return
     */
    @PostMapping(value = "replace-bind-file")
            public Boolean replaceBindFile(@RequestBody FileVO fileVO){
        return fileService.replaceBindFile(fileVO);
    }

    /**
     * @Description 批量移除业务原图片，并批量绑定新的图片到业务上
     * @param  fileVOs 附件对象
     * @return
     */
    @PostMapping(value = "replace-bind-batch-file")
            public Boolean replaceBindBatchFile(@RequestBody ArrayList<FileVO> fileVOs){
        return fileService.replaceBindBatchFile(fileVOs);
    }

    /**
     * @description 按业务ID查询附件
     * @param  businessIds 业务ids
     * @return java.util.List<com.itxinfei.travel.req.FileVO>
     */
    @PostMapping("find-in-business-ids")
            public List<FileVO> findInBusinessIds(@RequestBody ArrayList<Long> businessIds)  {
        return fileService.findInBusinessIds(businessIds);
    }

    /**
     * @Description 删除业务相关附件
     * @param businessIds 附件信息ids
     * @return
     */
    @DeleteMapping("delete-by-business-ids")
            public Boolean deleteByBusinessIds(@RequestBody ArrayList<Long> businessIds) {
        return fileService.deleteInBusinessIds(businessIds);
    }

    /**
     * @Description 定时清理文件
     * @return Boolean
     */
    @DeleteMapping("clear-file")
        public Boolean clearFile(){
        return fileService.clearFile();
    }

    /**
     * @Description 延迟清理文件
     * @return Boolean
     */
    @DeleteMapping("clear-file-id/{id}")
            public Boolean clearFileById(@PathVariable("id")String id){
        return fileService.clearFileById(id);
    }

}

