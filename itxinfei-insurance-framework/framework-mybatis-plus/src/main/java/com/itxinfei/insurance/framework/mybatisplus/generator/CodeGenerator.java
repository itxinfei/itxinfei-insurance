package com.itxinfei.insurance.framework.mybatisplus.generator;

import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.TemplateConfig;
import com.baomidou.mybatisplus.generator.config.TemplateType;
import com.baomidou.mybatisplus.generator.config.builder.CustomFile;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import com.itxinfei.insurance.framework.commons.utils.EmptyUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.function.Function;

/**
 * @Description：代码生成器
 *
 * <p>MyBatis-Plus 3.5 已移除 AutoGenerator / GlobalConfig 的无参构造，改为 FastAutoGenerator 的 Builder 链式调用。
 * 本类按新 API 重写，保留原配置项：生成开关、自定义模板路径、constant / enums / dto 扩展文件输出。
 * 原 {@code setSwagger2(true)} 改为 {@code enableSpringdoc()}，与项目已切换到 springdoc/OpenAPI 保持一致。</p>
 */
public class CodeGenerator {

    public static void autoGenerator() {

        //用来获取generrator.properties文件的配置信息
        final ResourceBundle rb = ResourceBundle.getBundle("generrator");

        String serviceProjectPath = rb.getString("serviceProjectPath");
        String dtoProjectPath = rb.getString("dtoOProjectPath");
        String parent = rb.getString("parent");
        String moduleName = rb.getString("moduleName");
        String[] tables = rb.getString("tableName").split(",");
        String[] superEntityColumns = rb.getString("superEntityColumns").split(",");
        String tablePrefix = rb.getString("tablePrefix");
        List<String> tablesFile = Arrays.asList(rb.getString("tablesFile").split(","));

        FastAutoGenerator
                .create(rb.getString("url"), rb.getString("userName"), rb.getString("password"))
                // 全局配置
                .globalConfig(builder -> builder
                        .author(rb.getString("author"))
                        .outputDir(serviceProjectPath + "/src/main/java")
                        .disableOpenDir()
                        .dateType(DateType.ONLY_DATE)
                        .enableSpringdoc())
                // 数据源驱动（MySQL 8 驱动名）
                .dataSourceConfig(builder -> builder.driverClassName("com.mysql.cj.jdbc.Driver"))
                // 包配置
                .packageConfig(builder -> builder
                        .parent(parent)
                        .moduleName(moduleName)
                        .controller("web")
                        .service("service")
                        .serviceImpl("service.impl")
                        .entity("pojo")
                        .mapper("mapper"))
                // 模板配置
                .templateConfig(builder -> applyTemplateConfig(builder, rb))
                // 策略配置
                .strategyConfig(builder -> applyStrategyConfig(builder, rb, tables, tablePrefix, superEntityColumns))
                // 自定义配置：模板可用的额外变量 + constant / enums / dto 扩展文件输出
                .injectionConfig(builder -> {
                    Map<String, Object> customMap = new HashMap<>(2);
                    customMap.put("tablesFile", tablesFile);
                    builder.customMap(customMap);
                    List<CustomFile> customFiles = buildCustomFiles(rb, dtoProjectPath, parent);
                    if (!customFiles.isEmpty()) {
                        builder.customFile(customFiles);
                    }
                })
                .templateEngine(new FreemarkerTemplateEngine())
                .execute();
    }

    /**
     * 模板开关：开启时若配置了自定义 ftl 路径则使用，关闭时禁用该模板类型。
     */
    private static void applyTemplateConfig(TemplateConfig.Builder builder, ResourceBundle rb) {
        applyTemplate(builder, rb, "entity", "entity.ftl.path", TemplateType.ENTITY);
        applyTemplate(builder, rb, "mapper", "mapper.ftl.path", TemplateType.MAPPER);
        applyTemplate(builder, rb, "service", "service.ftl.path", TemplateType.SERVICE);
        applyTemplate(builder, rb, "serviceImpl", "serviceImpl.ftl.path", TemplateType.SERVICE_IMPL);
        applyTemplate(builder, rb, "controller", "controller.ftl.path", TemplateType.CONTROLLER);
        // 原实现不再生成 mapper xml
        builder.disable(TemplateType.XML);
    }

    private static void applyTemplate(TemplateConfig.Builder builder, ResourceBundle rb,
                                      String switchKey, String pathKey, TemplateType templateType) {
        if (!enabled(rb, switchKey)) {
            builder.disable(templateType);
            return;
        }
        String templatePath = rb.getString(pathKey);
        if (EmptyUtil.isNullOrEmpty(templatePath)) {
            return;
        }
        switch (templateType) {
            case ENTITY:
                builder.entity(templatePath);
                break;
            case MAPPER:
                builder.mapper(templatePath);
                break;
            case SERVICE:
                builder.service(templatePath);
                break;
            case SERVICE_IMPL:
                builder.serviceImpl(templatePath);
                break;
            case CONTROLLER:
                builder.controller(templatePath);
                break;
            default:
                break;
        }
    }

    /**
     * 策略配置：表名、表前缀、父类字段、Lombok、REST 控制器。
     */
    private static void applyStrategyConfig(StrategyConfig.Builder builder, ResourceBundle rb,
                                            String[] tables, String tablePrefix, String[] superEntityColumns) {
        builder.addInclude(tables);
        if (!EmptyUtil.isNullOrEmpty(tablePrefix)) {
            builder.addTablePrefix(tablePrefix.split(","));
        }
        String superEntityClass = rb.getString("SuperEntityClass");
        if (!EmptyUtil.isNullOrEmpty(superEntityClass)) {
            builder.entityBuilder()
                    .enableLombok()
                    .superClass(superEntityClass)
                    .addSuperEntityColumns(superEntityColumns);
        } else {
            builder.entityBuilder()
                    .enableLombok()
                    .addSuperEntityColumns(superEntityColumns);
        }
        builder.controllerBuilder()
                .enableRestStyle()
                .enableHyphenStyle();
    }

    /**
     * 扩展文件：constant / enums / dto，输出到 dtoOProjectPath 对应源码目录。
     */
    private static List<CustomFile> buildCustomFiles(ResourceBundle rb, String dtoProjectPath, String parent) {
        List<CustomFile> customFiles = new ArrayList<>(3);
        if (enabled(rb, "constant")) {
            customFiles.add(customFile(rb, "constant.ftl.path", dtoProjectPath, parent + ".constant",
                    tableInfo -> tableInfo.getEntityName() + "CacheConstant" + StringPool.DOT_JAVA));
        }
        if (enabled(rb, "enums")) {
            customFiles.add(customFile(rb, "enums.ftl.path", dtoProjectPath, parent + ".enums",
                    tableInfo -> tableInfo.getEntityName() + "Enum" + StringPool.DOT_JAVA));
        }
        if (enabled(rb, "dto")) {
            customFiles.add(customFile(rb, "dto.ftl.path", dtoProjectPath, parent + ".dto",
                    tableInfo -> tableInfo.getEntityName() + "VO" + StringPool.DOT_JAVA));
        }
        return customFiles;
    }

    private static CustomFile customFile(ResourceBundle rb, String pathKey, String outputDir,
                                         String packageName, Function<TableInfo, String> nameFunction) {
        return new CustomFile.Builder()
                .templatePath(rb.getString(pathKey) + ".ftl")
                .filePath(outputDir + "/src/main/java")
                .packageName(packageName)
                .formatNameFunction(nameFunction)
                .enableFileOverride()
                .build();
    }

    private static boolean enabled(ResourceBundle rb, String key) {
        return "true".equals(rb.getString(key));
    }
}