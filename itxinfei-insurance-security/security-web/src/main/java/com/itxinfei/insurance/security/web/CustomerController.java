package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.CustomerVO;
import com.itxinfei.insurance.framework.commons.dto.security.CustomerVO;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.framework.commons.enums.security.CustomerEnum;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.security.service.ICustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：客户前端控制器
 */
@Slf4j
@RestController
@RequestMapping("customer")
public class CustomerController {

    @Autowired
    ICustomerService customerService;

    /***
     * @description 多条件查询客户分页列表
     * @param customerVO 客户Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<CustomerVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<CustomerVO>> findCustomerVOPage(
                                    @RequestBody CustomerVO customerVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<CustomerVO> customerVOPage = customerService.findCustomerPage(customerVO, pageNum, pageSize);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,customerVOPage);
    }

    /**
     * @Description 修改客户
     * @param customerVO 客户Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateCustomer(@RequestBody CustomerVO customerVO) {
        Boolean flag = customerService.updateCustomer(customerVO);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询客户列表
     * @param customerVO 客户Vo对象
     * @return List<CustomerVO>
     */
    @PostMapping("list")
            public ResponseResult<List<CustomerVO>> customerList(@RequestBody CustomerVO customerVO) {
        List<CustomerVO> customerVOList = customerService.findCustomerList(customerVO);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,customerVOList);
    }

    @PostMapping("current-customer")
        ResponseResult<CustomerVO> findCurrentCustomer()  {
        CustomerVO customerVO = BeanConv.toBean(SubjectContent.getUserVO(),CustomerVO.class);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,customerVO);
    }

    /**
     * @Description 重置密码
     * @param customerId 客户Vo对象
     * @return Boolean 是否修改成功
     */
    @PostMapping("reset-passwords/{customerId}")
            public ResponseResult<Boolean> resetPasswords(@PathVariable("customerId") String customerId) {
        Boolean flag = customerService.resetPasswords(customerId);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,flag);
    }

    /**
     * @Description 登录验证码
     * @param mobile 手机号码
     * @return
     */
    @PostMapping("loginCode/{mobile}")
            ResponseResult<Boolean> loginCode(@PathVariable("mobile")String mobile) {
        Boolean flag = customerService.sendLoginCode(mobile);
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,flag);
    }

    /**
     * @Description 注册
     * @param customerVO 客户信息
     * @return
     */
            @PostMapping("register-user")
    ResponseResult<UserVO> registerUser(@RequestBody CustomerVO customerVO){
        return ResponseResultBuild.build(CustomerEnum.SUCCEED,BeanConv.toBean(customerService.createCustomer(customerVO),UserVO.class));
    }

}
