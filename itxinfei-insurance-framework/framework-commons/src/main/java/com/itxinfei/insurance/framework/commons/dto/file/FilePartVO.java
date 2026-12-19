package com.itxinfei.insurance.framework.commons.dto.file;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FilePartVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public FilePartVO(Long id, String dataState, String uploadId, Integer partNumber, Long partSize, String uploadResult, String md5, String bucketName, String fileName, String storeFlag, String companyNo) {
        super(id, dataState);
        this.uploadId = uploadId;
        this.partNumber = partNumber;
        this.partSize = partSize;
        this.uploadResult = uploadResult;
        this.md5 = md5;
        this.bucketName = bucketName;
        this.fileName = fileName;
        this.storeFlag = storeFlag;
        this.companyNo = companyNo;
    }

        private String uploadId;

        private Integer partNumber;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long partSize;

        private String uploadResult;

        private String md5;

        private String bucketName;

        private String fileName;

        private String storeFlag;

        private String companyNo;

}
