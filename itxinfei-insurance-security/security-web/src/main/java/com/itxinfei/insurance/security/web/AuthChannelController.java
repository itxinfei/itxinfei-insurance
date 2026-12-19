package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.AuthChannelVO;
import com.itxinfei.insurance.framework.commons.enums.basic.BaseEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.security.service.IAuthChannelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName AuthChannelController.java
 * @Description 三方通道配置
 */
@RestController
@RequestMapping("auth-channel")
@Slf4j
public class AuthChannelController {

    @Autowired
    IAuthChannelService authChannelService;

    /**
     * @Description 三方通道配置列表
     * @param authChannelVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<AuthChannelVO>> findAuthChannelVOPage(
        @RequestBody AuthChannelVO authChannelVO,
        @PathVariable("pageNum") int pageNum,
        @PathVariable("pageSize") int pageSize) {
        Page<AuthChannelVO> authChannelVOPage = authChannelService.findAuthChannelPage(authChannelVO, pageNum, pageSize);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,authChannelVOPage);
    }

    /**
     * @Description 添加三方通道配置
     * @param authChannelVO 对象信息
     * @return
     */
    @PostMapping
            ResponseResult<AuthChannelVO> createAuthChannel(@RequestBody AuthChannelVO authChannelVO) {
        AuthChannelVO authChannelVOResult = authChannelService.createAuthChannel(authChannelVO);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,authChannelVOResult);
    }

    /**
     * @Description 修改三方通道配置
     * @param authChannelVO 对象信息
     * @return
     */
    @PatchMapping
            ResponseResult<Boolean> updateAuthChannel(@RequestBody AuthChannelVO authChannelVO) {
        Boolean flag = authChannelService.updateAuthChannel(authChannelVO);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,flag);
    }

}
