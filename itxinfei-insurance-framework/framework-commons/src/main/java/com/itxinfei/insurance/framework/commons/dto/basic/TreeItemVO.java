package com.itxinfei.insurance.framework.commons.dto.basic;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @Description：树结构体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreeItemVO implements Serializable {

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    public String id;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    public String parentId;

        public String label;

        public Boolean isChecked;

        public String systemCode;

        public String isLeaf;

        public List<TreeItemVO> children;
}
