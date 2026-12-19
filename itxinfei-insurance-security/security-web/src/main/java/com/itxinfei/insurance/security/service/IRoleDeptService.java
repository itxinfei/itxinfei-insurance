package com.itxinfei.insurance.security.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.insurance.security.pojo.RoleDept;

import java.util.List;

/**
 * @ClassName IRoleDeptService.java
 * @Description 角色部门关联表
 */
public interface IRoleDeptService extends IService<RoleDept> {

    /***
     * @description 删除角色对应数据权限
     * @param roleId
     * @return
     */
    Boolean deleteRoleDeptByRoleId(Long roleId);

    /***
     * @description 批量删除
     * @param roleIds
     * @return
     */
    Boolean deleteRoleDeptInRoleId(List<Long> roleIds);

}
