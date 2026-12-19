package com.itxinfei.insurance.framework.mybatisplus.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusProperties;
import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.DataPermissionInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.google.common.collect.Lists;
import com.itxinfei.insurance.framework.commons.utils.EmptyUtil;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.framework.mybatisplus.constant.MybatisPlusConstant;
import com.itxinfei.insurance.framework.mybatisplus.handler.AutoMetaObjectHandler;
import com.itxinfei.insurance.framework.mybatisplus.handler.ItxinfeiDataPermissionHandler;
import com.itxinfei.insurance.framework.mybatisplus.properties.DataSecurityProperties;
import com.itxinfei.insurance.framework.mybatisplus.properties.TenantProperties;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.StringValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description：配置文件
 */
@Slf4j
//申明此类为配置类
@Configuration
//读取配置
@EnableConfigurationProperties({MybatisPlusProperties.class, TenantProperties.class,DataSecurityProperties.class})
public class MyBatisPlusConfig {

    @Autowired
    MybatisPlusProperties mybatisPlusProperties;

    @Autowired
    TenantProperties tenantProperties;

    @Autowired
    DataSecurityProperties dataSecurityProperties;

    /**
     * @Description mybatis提供的主键生成策略【制定雪花】
     */
    @Bean
    public IdentifierGenerator identifierGenerator() {

        return new DefaultIdentifierGenerator();
    }

    /**
     * 自动填充
     */
    @Bean
    @ConditionalOnMissingBean
    public AutoMetaObjectHandler myMetaObjectHandler() {

        return new AutoMetaObjectHandler();
    }

    /**
     * 新的分页插件,一缓和二缓遵循mybatis的规则,
     * 需要设置 MybatisConfiguration#useDeprecatedExecutor = false
     * 避免缓存出现问题(该属性会在旧插件移除后一同移除)
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 如果用了分页插件注意
        // 先 add TenantLineInnerInterceptor
        // 再 add PaginationInnerInterceptor
        // 用了分页插件必须设置 MybatisConfiguration#useDeprecatedExecutor = false
        //多租户租插件
        interceptor.addInnerInterceptor(companyNoInterceptor());
        //数据权限插件（本人 + 部门，MP 3.5 官方扩展点）
        interceptor.addInnerInterceptor(new DataPermissionInterceptor(
                new ItxinfeiDataPermissionHandler(dataSecurityProperties)));
        //分页的插件
        interceptor.addInnerInterceptor(paginationInnerInterceptor());
        return interceptor;
    }

    @Bean
    public TenantLineInnerInterceptor companyNoInterceptor() {
        return new TenantLineInnerInterceptor(new TenantLineHandler() {

            @Override
            public Expression getTenantId() {
                //从当前的SubjectContent上下文中获取用户信息CompanyNo
                String companyNo = SubjectContent.getCompanyNo();
                return companyNo==null ? null : new StringValue(companyNo);
            }

            @Override
            public String getTenantIdColumn() {

                return MybatisPlusConstant.COMPANY_NO;
            }

            @Override
            public boolean ignoreTable(String tableName) {
                //如果当前为默认管理平台则忽略表
//                String companyNo = SubjectContent.getCompanyNo();
//                if (tenantProperties.getDefaultCompanyNo().equals(companyNo)){
//                    log.info("默认企业查询，忽略表：{}", tableName);
//                    return true;
//                }
                //如果tableName出现在忽略配置中则不添加企业查询条件
                List<String> tableNameList = tenantProperties.getIgnoreCompanyTables();
                if (!EmptyUtil.isNullOrEmpty(tableNameList)&&tableNameList.contains(tableName)) {
                    log.info("企业隐式传参为空，忽略表：{}", tableName);
                    return true;
                }
                //如果查询字段值为空则不添加企业查询条件
                Expression tenantId = this.getTenantId();
                if (EmptyUtil.isNullOrEmpty(tenantId)) {
                    log.info("企业隐式传参为空，忽略表：{}", tableName);
                    return true;
                }
                return false;
            }
        });
    }

    //分页的插件配置
    @Bean
    public PaginationInnerInterceptor paginationInnerInterceptor() {
        return new PaginationInnerInterceptor(DbType.MYSQL);
    }
}
