package com.itxinfei.insurance.framework.commons.dto.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @Description：菜单meta属性
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenuMetaVO implements Serializable {

    private static final long serialVersionUID = 1L;

        private String title;

        private String icon;

        private List<String> roles;
}
