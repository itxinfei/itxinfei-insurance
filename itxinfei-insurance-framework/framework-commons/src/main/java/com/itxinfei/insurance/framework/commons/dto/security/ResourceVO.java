package com.itxinfei.insurance.framework.commons.dto.security;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itxinfei.insurance.framework.commons.dto.basic.BaseVO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @Description：权限表
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ResourceVO extends BaseVO {

    private static final long serialVersionUID = 1L;

    @Builder
    public ResourceVO(Long id, String dataState, String resourceNo, String parentResourceNo, String resourceName,
                       String resourceType, String requestPath, String label, Integer sortNo, String icon,
                       String remark, String[] checkedResourceNos, Long roleId) {
        super(id, dataState);
        this.resourceNo = resourceNo;
        this.parentResourceNo = parentResourceNo;
        this.resourceName = resourceName;
        this.resourceType = resourceType;
        this.requestPath = requestPath;
        this.label = label;
        this.sortNo = sortNo;
        this.icon = icon;
        this.remark = remark;
        this.checkedResourceNos = checkedResourceNos;
        this.roleId = roleId;
    }

        private String resourceNo;

        private String parentResourceNo;

        private String resourceName;

        private String resourceType;

        private String requestPath;

        private String label;

        private Integer sortNo;

        private String icon;

        private String remark;

        private String[] checkedResourceNos;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long roleId;

}
