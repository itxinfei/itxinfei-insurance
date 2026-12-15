package com.itheima.bolee.insurance.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * SeekAdviceVO
 *
 * @author: wgl
 * @describe: 健康咨询VO类
 * @date: 2022/12/28 10:10
 */
@Data
@NoArgsConstructor
public class SeekAdviceVO {

        private List<String>  sickList;

        private String  insuranceId;

}
