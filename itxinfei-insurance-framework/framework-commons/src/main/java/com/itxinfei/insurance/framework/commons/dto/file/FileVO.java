package com.itxinfei.insurance.framework.commons.dto.file;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.constant.file.FileConstant;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description：附件表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FileVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public FileVO(Long id, String dataState, Long businessId, String businessType, String suffix, String fileName, String pathUrl, String storeFlag, String bucketName, String base64Image, String uploadId, Boolean autoCatalog, String md5, List<String> partETags, String status, String companyNo) {
        super(id, dataState);
        this.businessId = businessId;
        this.businessType = businessType;
        this.suffix = suffix;
        this.fileName = fileName;
        this.pathUrl = pathUrl;
        this.storeFlag = storeFlag;
        this.bucketName = bucketName;
        this.base64Image = base64Image;
        this.uploadId = uploadId;
        this.autoCatalog = autoCatalog;
        this.md5 = md5;
        this.partETags = partETags;
        this.status = status;
        this.companyNo = companyNo;
    }

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long businessId;

        private String businessType;

        private String suffix;

        private String fileName;

        private String pathUrl;

        private String storeFlag;

        private String bucketName;

        private String base64Image;

        private String uploadId;

        private Boolean autoCatalog;

        private String md5;

        private List<String> partETags;

        private String status;

        private String companyNo;

        private String isHistory;

}
