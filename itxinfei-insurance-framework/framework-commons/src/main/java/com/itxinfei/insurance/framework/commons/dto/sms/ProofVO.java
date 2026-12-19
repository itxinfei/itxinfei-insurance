package com.itxinfei.insurance.framework.commons.dto.sms;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName Proof.java
 * @Description 证明文件对象
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode
public class ProofVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Builder
    public ProofVO(String proofImage, String proofType) {
        this.proofImage = proofImage;
        this.proofType = proofType;
    }

        private String proofImage;

        private String proofType;

}
