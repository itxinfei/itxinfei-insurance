package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.framework.commons.enums.security.UserEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.security.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：用户前端控制器
 */
@Slf4j
@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    IUserService userService;

    /***
     * @description 多条件查询用户分页列表
     * @param userVO 用户Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<UserVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<UserVO>> findUserVOPage(
                                    @RequestBody UserVO userVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<UserVO> userVOPage = userService.findUserPage(userVO, pageNum, pageSize);
        return ResponseResultBuild.build(UserEnum.SUCCEED,userVOPage);
    }

    /**
     * @Description 保存用户
     * @param userVO 用户Vo对象
     * @return UserVO
     */
    @PutMapping
            public ResponseResult<UserVO> createUser(@RequestBody UserVO userVO) {
        UserVO userVOResult = userService.createUser(userVO);
        return ResponseResultBuild.build(UserEnum.SUCCEED,userVOResult);
    }

    /**
     * @Description 修改用户
     * @param userVO 用户Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateUser(@RequestBody UserVO userVO) {
        Boolean flag = userService.updateUser(userVO);
        return ResponseResultBuild.build(UserEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询用户列表
     * @param userVO 用户Vo对象
     * @return List<UserVO>
     */
    @PostMapping("list")
            public ResponseResult<List<UserVO>> userList(@RequestBody UserVO userVO) {
        List<UserVO> userVOList = userService.findUserList(userVO);
        return ResponseResultBuild.build(UserEnum.SUCCEED,userVOList);
    }

    @PostMapping("current-user")
        ResponseResult<UserVO> findCurrentUser()  {
        UserVO userVO = SubjectContent.getUserVO();
        return ResponseResultBuild.build(UserEnum.SUCCEED,userVO);
    }

    /**
     * @Description 重置密码
     * @param userId 用户Vo对象
     * @return Boolean 是否修改成功
     */
    @PostMapping("reset-passwords/{userId}")
            public ResponseResult<Boolean> resetPasswords(@PathVariable("userId") String userId) {
        Boolean flag = userService.resetPasswords(userId);
        return ResponseResultBuild.build(UserEnum.SUCCEED,flag);
    }

}
