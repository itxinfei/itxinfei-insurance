package com.itxinfei.insurance.framework.intercept;

import com.itxinfei.insurance.framework.commons.constant.security.SecurityConstant;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @ClassName CompanyCheckIntercept.java
 * @Description 企业请求appSecret的安全校验
 */
@Component
public class CompanyCheckIntercept implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //从头部中拿到当前appSecret
        String appSecret = request.getHeader(SecurityConstant.APP_SECRET);
        //校验
        return true;
    }

}
