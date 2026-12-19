package com.itxinfei.insurance.security.feign;

import com.itxinfei.insurance.security.service.ICustomerService;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.framework.commons.dto.security.CustomerVO;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName CustomerAdapterController.java
 * @Description 客户适配controller
 */
@RestController
@RequestMapping("customer-feign")
@Slf4j
public class CustomerFeignController {

    @Autowired
    ICustomerService customerService;

    /**
     * @Description 按用户名查找用户
     * @param username 登录名
     * @return
     */
            @PostMapping("username-login/{username}/{companyNo}")
    UserVO usernameLogin(@PathVariable("username") String username,@PathVariable("companyNo") String companyNo){
        return customerService.usernameLogin(username,companyNo);

    }

    /**
     * @Description 按用户手机查找用户
     * @param mobile 登录名
     * @return
     */
            @PostMapping("mobile-login/{mobile}/{companyNo}")
    UserVO mobileLogin(@PathVariable("mobile")String mobile,@PathVariable("companyNo") String companyNo){
        return customerService.mobileLogin(mobile,companyNo);

    }

    /**
     * @Description 按用户openid查找用户
     * @param openId 登录名
     * @return
     */
            @PostMapping("wechat-login/{openId}/{companyNo}")
    UserVO wechatLogin(@PathVariable("openId") String openId,@PathVariable("companyNo") String companyNo){
        return customerService.wechatLogin(openId,companyNo);
    }

    /**
     * @Description 注册
     * @param customerVO 客户信息
     * @return
     */
            @PostMapping("register-user")
    UserVO registerUser(@RequestBody CustomerVO customerVO){
        return BeanConv.toBean(customerService.createCustomer(customerVO),UserVO.class);
    }

    /**
     * 修改用户真实姓名
     * @param userId
     * @param name
     * @return
     */
    @PostMapping("update-real-name")
    Boolean updateRealName(@RequestParam("userId") String userId,@RequestParam("name")  String name){
        return customerService.updateRealName(userId,name);
    }
}
