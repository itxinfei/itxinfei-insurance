package com.itxinfei.insurance.wenxin.chains;

import com.itxinfei.insurance.wenxin.dto.ParamsDTO;
import com.itxinfei.insurance.wenxin.dto.RequestResultDTO;

/**
 * 问答统一模板类
 */
public interface QuestionService {

    /**
     * 向百度文心一言发送请求
     */
    public RequestResultDTO doRequest(ParamsDTO params);

}
