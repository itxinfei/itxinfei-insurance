package com.itxinfei.insurance.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName JsonScoreAttribute.java
 * @Description 保障项打分对象
 */
@Data
@NoArgsConstructor
public class JsonScoreAttribute implements Serializable {

    @Builder
    public JsonScoreAttribute(String name, String val,String scorre) {
        this.name = name;
        this.val = val;
        this.scorre = scorre;
    }

        private String name;

        private String val;

        private String scorre;

}
