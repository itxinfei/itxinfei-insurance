package com.itxinfei.insurance.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName JsonAttribute.java
 * @Description TODO
 */
@Data
@NoArgsConstructor
public class JsonAttribute implements Serializable {

    @Builder
    public JsonAttribute(String name, String val) {
        this.name = name;
        this.val = val;
    }

        private String name;

        private String val;

        private String unit;

        private String calculatedVal;

}
