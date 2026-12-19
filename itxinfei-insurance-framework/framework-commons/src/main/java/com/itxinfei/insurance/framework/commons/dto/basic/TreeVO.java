package com.itxinfei.insurance.framework.commons.dto.basic;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @description: 树显示类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TreeVO implements Serializable {

		private List<TreeItemVO> items;

		private List<String> checkedIds;

		private List<String> expandedIds;

}
