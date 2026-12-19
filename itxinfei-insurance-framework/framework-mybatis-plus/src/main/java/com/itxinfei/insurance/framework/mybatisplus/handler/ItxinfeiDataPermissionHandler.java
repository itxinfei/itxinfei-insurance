package com.itxinfei.insurance.framework.mybatisplus.handler;

import com.baomidou.mybatisplus.extension.plugins.handler.MultiDataPermissionHandler;
import com.itxinfei.insurance.framework.commons.utils.EmptyUtil;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.framework.mybatisplus.constant.MybatisPlusConstant;
import com.itxinfei.insurance.framework.mybatisplus.properties.DataSecurityProperties;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.schema.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 行级数据权限处理器（本人 + 部门）。
 *
 * <p>原实现是基于 jsqlparser 4 与 MP 3.4 的自研 InnerInterceptor；升级到 MP 3.5 + jsqlparser 5 后，
 * 改为 MP 官方 {@link MultiDataPermissionHandler} 扩展点，语义保持一致：</p>
 * <ul>
 *   <li>本人口径：数据权限开启「仅本人」时追加 create_by = 当前用户</li>
 *   <li>部门口径：数据权限包含部门集合时追加 dept_no IN (...)</li>
 *   <li>忽略表：出现在 ignoreDataSecurityTables 中的表不追加任何条件</li>
 * </ul>
 */
@Slf4j
public class ItxinfeiDataPermissionHandler implements MultiDataPermissionHandler {

    private final DataSecurityProperties dataSecurityProperties;

    public ItxinfeiDataPermissionHandler(DataSecurityProperties dataSecurityProperties) {
        this.dataSecurityProperties = dataSecurityProperties;
    }

    @Override
    public Expression getSqlSegment(Table table, Expression where, String mappedStatementId) {
        String tableName = table.getName();
        List<String> ignoreTables = dataSecurityProperties.getIgnoreDataSecurityTables();
        if (!EmptyUtil.isNullOrEmpty(ignoreTables) && ignoreTables.contains(tableName)) {
            log.debug("数据权限忽略表：{}", tableName);
            return null;
        }
        String prefix = aliasPrefix(table);
        List<String> conditions = new ArrayList<>(2);
        String personCondition = personCondition(prefix);
        if (personCondition != null) {
            conditions.add(personCondition);
        }
        String deptCondition = deptCondition(prefix);
        if (deptCondition != null) {
            conditions.add(deptCondition);
        }
        if (conditions.isEmpty()) {
            return null;
        }
        String sqlSegment = String.join(" AND ", conditions);
        try {
            return CCJSqlParserUtil.parseCondExpression(sqlSegment);
        } catch (JSQLParserException e) {
            log.warn("数据权限条件解析失败，已跳过：{}", sqlSegment, e);
            return null;
        }
    }

    private String personCondition(String prefix) {
        if (EmptyUtil.isNullOrEmpty(SubjectContent.getUserVO())
                || EmptyUtil.isNullOrEmpty(SubjectContent.getUserVO().getDataSecurityVO())) {
            return null;
        }
        Boolean yourselfData = SubjectContent.getUserVO().getDataSecurityVO().getYouselfData();
        if (yourselfData == null || !yourselfData) {
            return null;
        }
        Long userId = SubjectContent.getUserVO().getId();
        if (userId == null) {
            return null;
        }
        return prefix + MybatisPlusConstant.CREATE_BY + " = '" + userId + "'";
    }

    private String deptCondition(String prefix) {
        if (EmptyUtil.isNullOrEmpty(SubjectContent.getUserVO())
                || EmptyUtil.isNullOrEmpty(SubjectContent.getUserVO().getDataSecurityVO())) {
            return null;
        }
        List<String> deptNos = SubjectContent.getUserVO().getDataSecurityVO().getDeptNos();
        if (EmptyUtil.isNullOrEmpty(deptNos)) {
            return null;
        }
        String values = deptNos.stream()
                .filter(deptNo -> deptNo != null && !deptNo.isBlank())
                .map(deptNo -> "'" + deptNo.replace("'", "''") + "'")
                .collect(Collectors.joining(","));
        if (values.isEmpty()) {
            return null;
        }
        return prefix + MybatisPlusConstant.DATA_DEPT_NO + " IN (" + values + ")";
    }

    private String aliasPrefix(Table table) {
        if (table.getAlias() != null && table.getAlias().getName() != null) {
            return table.getAlias().getName() + ".";
        }
        return "";
    }
}
