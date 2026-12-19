package com.itxinfei.insurance.insurance.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @ClassName JsonAttribute.java
 * @Description TODO
 */
@Data
@NoArgsConstructor
public class RangJsonAttribute implements Serializable {

    @Builder
    public RangJsonAttribute(String start, String startUnit, String end, String endUnit) {
        this.start = start;
        this.startUnit = startUnit;
        this.end = end;
        this.endUnit = endUnit;
    }

        private String start;

        private String startUnit;

        private String end;

        private String endUnit;

}
