package com.itxinfei.insurance.file.hystrix;

import com.itxinfei.insurance.file.feign.FileDownLoadFeign;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import org.springframework.stereotype.Component;

/**
 * @ClassName FileHystrix.java
 * @Description FileFeign的Hystrix
 */
@Component
public class FileDownLoadHystrix implements FileDownLoadFeign {

    @Override
    public FileVO downLoad(Long fileId) {
        return null;
    }
}
