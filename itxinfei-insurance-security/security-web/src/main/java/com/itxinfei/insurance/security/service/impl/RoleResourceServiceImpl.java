package com.itxinfei.insurance.security.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.security.mapper.RoleResourceMapper;
import com.itxinfei.insurance.security.pojo.RoleResource;
import com.itxinfei.insurance.security.service.IRoleResourceService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description：角色资源关联表服务实现类
 */
@Service
public class RoleResourceServiceImpl extends ServiceImpl<RoleResourceMapper, RoleResource> implements IRoleResourceService {

    @Override
    public Boolean deleteRoleResourceByRoleId(Long roleId) {
        UpdateWrapper<RoleResource> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RoleResource::getRoleId,roleId);
        return remove(updateWrapper);
    }

    @Override
    public Boolean deleteRoleResourceInRoleId(List<Long> roleIds) {
        UpdateWrapper<RoleResource> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().in(RoleResource::getRoleId,roleIds);
        return remove(updateWrapper);
    }
}
