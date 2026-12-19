package com.itxinfei.insurance.framework.feign.interceptor;

import com.itxinfei.insurance.framework.commons.constant.security.SecurityConstant;
import com.itxinfei.insurance.framework.commons.utils.EmptyUtil;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import feign.RequestInterceptor;
import feign.RequestTemplate;

/**
 * @ClassName FeignAuthRequestInterceptor.java
 * @Description feign请求授权拦截器
 */
public class FeignAuthInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {

        if (!EmptyUtil.isNullOrEmpty(SubjectContent.getUserToken())){
            template.header(SecurityConstant.USER_TOKEN, SubjectContent.getUserToken());
        }

    }
}
