package com.itxinfei.insurance.security.feign;

import com.itxinfei.insurance.framework.commons.dto.security.*;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.security.pojo.User;
import com.itxinfei.insurance.security.service.IResourceService;
import com.itxinfei.insurance.security.service.IRoleService;
import com.itxinfei.insurance.security.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName UserAdapterController.java
 * @Description 用户适配controller
 */
@RestController
@RequestMapping("user-feign")
@Slf4j
public class UserFeignController {

    @Autowired
    IUserService userService;

    @Autowired
    IRoleService roleService;

    @Autowired
    IResourceService resourceService;

    /**
     * @Description 按用户名查找用户
     * @param username 登录名
     * @return
     */
            @PostMapping("username-login/{username}/{companyNo}")
    UserVO usernameLogin(@PathVariable("username") String username,@PathVariable("companyNo") String companyNo){
        return userService.usernameLogin(username,companyNo);

    }

    /**
     * @Description 按用户手机查找用户
     * @param mobile 登录名
     * @return
     */
            @PostMapping("mobile-login/{mobile}/{companyNo}")
    UserVO mobileLogin(@PathVariable("mobile")String mobile,@PathVariable("companyNo") String companyNo){
        return userService.mobileLogin(mobile,companyNo);

    }

    /**
     * @Description 按用户openid查找用户
     * @param openId 登录名
     * @return
     */
            @PostMapping("wechat-login/{openId}/{companyNo}")
    UserVO wechatLogin(@PathVariable("openId") String openId,@PathVariable("companyNo") String companyNo){
        return userService.wechatLogin(openId,companyNo);

    }

    /**
     * @Description 查找用户所有角色
     * @param userId 用户Id
     * @return
     */
    @PostMapping("find-role-user/{userId}")
            List<RoleVO> findRoleByUserId(@PathVariable("userId")Long userId){
        return roleService.findRoleVOListByUserId(userId);
    }

    /**
     * @Description 查询用户有资源
     * @param userId 用户Id
     * @return
     */
    @PostMapping("find-resoure-user/{userId}")
            List<ResourceVO> findResourceByUserId(@PathVariable("userId")Long userId){
        return resourceService.findResourceVOListByUserId(userId);
    }

    /***
     * @description 查询用户数据权限
     * @param queryDataSecurityVO 角色列表
     *
     * @return
     */
            @PostMapping(value = "user-data-security")
    DataSecurityVO userDataSecurity(@RequestBody QueryDataSecurityVO queryDataSecurityVO ){
        return userService.userDataSecurity(queryDataSecurityVO.getRoleVOs(),queryDataSecurityVO.getUserId());
    }

    /***
     * @description 根据用户id查询出用户信息
     * @param userId 角色id
     * @return
     */
            @PostMapping(value = "find-user-by-id")
    UserVO userDataSecurity(@RequestParam("userId") Long userId){
        return BeanConv.toBean(userService.getById(userId),UserVO.class);
    }
}
