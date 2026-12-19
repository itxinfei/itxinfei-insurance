package com.itxinfei.insurance.wenxin.config;

import com.itxinfei.insurance.wenxin.WenXinGptServiceImpl;
import com.itxinfei.insurance.wenxin.WenXinService;
import com.itxinfei.insurance.wenxin.chains.TotalChain;
import com.itxinfei.insurance.wenxin.chains.impl.QuestionChain;
import com.itxinfei.insurance.wenxin.chains.impl.TokenChain;
import com.itxinfei.insurance.wenxin.manage.TokenManage;
import org.springframework.beans.BeansException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * WenXinConfgInit
 *
 * @describe: 文心一眼统一配置类
 * @date: 2022/12/28 10:10
 */
@Configuration
public class WenXinConfgInit implements ApplicationContextAware {

    @Bean
    @ConditionalOnMissingBean
    public TotalChain initTtoalChain() {
        return new TotalChain();
    }

    @Bean
    @ConditionalOnMissingBean
    public QuestionChain initQuestionChain() {
        return new QuestionChain();

    }

    @Bean
    @ConditionalOnMissingBean
    public TokenChain initTokenChain() {
        return new TokenChain();
    }

    @Bean
    @ConditionalOnMissingBean
    public WenXinGtpSourceConfig configInit(){
        return new WenXinGtpSourceConfig();
    }

    @Bean
    @ConditionalOnMissingBean
    public WenXinService initService(){
        return new WenXinGptServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public TokenManage initManage(){
        return new TokenManage();
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        TotalChain totalChain = applicationContext.getBean(TotalChain.class);
        TokenChain tokenChain = applicationContext.getBean(TokenChain.class);
        QuestionChain questionChain = applicationContext.getBean(QuestionChain.class);
        totalChain.addChain(tokenChain);
        totalChain.addChain(questionChain);
    }
}
