package com.itxinfei.insurance.security.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.security.mapper.RoleDeptMapper;
import com.itxinfei.insurance.security.pojo.RoleDept;
import com.itxinfei.insurance.security.service.IRoleDeptService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description：权限表服务实现类
 */
@Service
public class RoleDeptServiceImpl extends ServiceImpl<RoleDeptMapper, RoleDept> implements IRoleDeptService {

    @Override
    public Boolean deleteRoleDeptByRoleId(Long roleId) {
        UpdateWrapper<RoleDept> updateWrapper = new UpdateWrapper();
        updateWrapper.lambda().eq(RoleDept::getRoleId,roleId);
        return remove(updateWrapper);
    }

    @Override
    public Boolean deleteRoleDeptInRoleId(List<Long> roleIds) {
        UpdateWrapper<RoleDept> updateWrapper = new UpdateWrapper();
        updateWrapper.lambda().in(RoleDept::getRoleId,roleIds);
        return remove(updateWrapper);
    }

}
