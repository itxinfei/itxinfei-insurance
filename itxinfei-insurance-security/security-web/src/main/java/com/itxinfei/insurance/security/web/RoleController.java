package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.RoleVO;
import com.itxinfei.insurance.framework.commons.enums.security.RoleEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.security.service.IRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：角色前端控制器
 */
@Slf4j
@RestController
@RequestMapping("role")
public class RoleController {

    @Autowired
    IRoleService roleService;

    /***
     * @description 多条件查询角色分页列表
     * @param roleVO 角色Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<RoleVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<RoleVO>> findRoleVOPage(
                                    @RequestBody RoleVO roleVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<RoleVO> roleVOPage = roleService.findRolePage(roleVO, pageNum, pageSize);
        return ResponseResultBuild.build(RoleEnum.SUCCEED,roleVOPage);
    }

    /**
     * @Description 保存角色
     * @param roleVO 角色Vo对象
     * @return RoleVO
     */
    @PutMapping
            public ResponseResult<RoleVO> createRole(@RequestBody RoleVO roleVO) {
        RoleVO roleVOResult = roleService.createRole(roleVO);
        return ResponseResultBuild.build(RoleEnum.SUCCEED,roleVOResult);
    }

    /**
     * @Description 修改角色
     * @param roleVO 角色Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateRole(@RequestBody RoleVO roleVO) {
        Boolean flag = roleService.updateRole(roleVO);
        return ResponseResultBuild.build(RoleEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询角色列表
     * @param roleVO 角色Vo对象
     * @return List<RoleVO>
     */
    @PostMapping("list")
            public ResponseResult<List<RoleVO>> roleList(@RequestBody RoleVO roleVO) {
        List<RoleVO> roleVOList = roleService.findRoleList(roleVO);
        return ResponseResultBuild.build(RoleEnum.SUCCEED,roleVOList);
    }

}
