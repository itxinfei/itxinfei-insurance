package com.itheima.bolee.insurance.dto;

import lombok.*;

import java.util.List;

/**
 * InsuranceTypeInfoVO
 *
 * @author: wgl
 * @describe: 保险类型下的保险VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsuranceTypeInfoVO {

        private String checkRule;

        private List<InsuranceVO> data;
}
