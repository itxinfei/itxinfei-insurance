package com.itheima.bolee.insurance.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * QuestionDTO
 *
 * @author: wgl
 * @describe: 问题对象
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class QuestionVO {

        private String questionKey;

        private String title;

        private List<ChosesVO> choses;
}