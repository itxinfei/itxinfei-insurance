package com.itxinfei.insurance.file.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：附件
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_file")
public class File extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public File(Long id, String dataState, Long businessId, String businessType, String suffix, String fileName, String pathUrl, String storeFlag, String bucketName, String uploadId, String md5, String status, String companyNo) {
        super(id, dataState);
        this.businessId = businessId;
        this.businessType = businessType;
        this.suffix = suffix;
        this.fileName = fileName;
        this.pathUrl = pathUrl;
        this.storeFlag = storeFlag;
        this.bucketName = bucketName;
        this.uploadId = uploadId;
        this.md5 = md5;
        this.status = status;
        this.companyNo = companyNo;
    }

        private Long businessId;

        private String businessType;

        private String suffix;

        private String fileName;

        private String pathUrl;

        private String storeFlag;

        private String bucketName;

        private String uploadId;

        private String md5;

        private String status;

        private String companyNo;

}
