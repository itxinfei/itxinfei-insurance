package com.itheima.bolee.insurance.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * HomePeopleVO
 *
 * @author: wgl
 * @describe: 家庭人身保障
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HomePeopleVO {

        private String name;

        private List<InsureTypeOnHomePeopleVO> type;

        private String relation;

        private String sex;
}
