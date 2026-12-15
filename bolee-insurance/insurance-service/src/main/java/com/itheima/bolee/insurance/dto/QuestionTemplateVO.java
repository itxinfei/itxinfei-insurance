package com.itheima.bolee.insurance.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * QuestionTemplateDTO
 *
 * @author: wgl
 * @describe: 问卷对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class QuestionTemplateVO {

        private List<SickVO> sicks;

        private Map<String,List<QuestionVO>> questions;
}
