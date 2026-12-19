package com.itxinfei.insurance.insurance.web;

import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.constant.basic.SuperConstant;
import com.itxinfei.insurance.framework.commons.dto.security.CustomerVO;
import com.itxinfei.insurance.framework.commons.dto.security.UserVO;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.framework.commons.utils.SubjectContent;
import com.itxinfei.insurance.insurance.dto.*;
import com.itxinfei.insurance.insurance.service.ICustomerCardService;
import com.itxinfei.insurance.insurance.service.ICustomerInfoService;
import com.itxinfei.insurance.insurance.service.ICustomerRelationService;
import com.itxinfei.insurance.insurance.service.IWarrantyService;
import com.itxinfei.insurance.security.feign.CustomerFeign;
import com.itxinfei.insurance.wenxin.WenXinService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName MineController.java
 * @Description 我的
 */
@Slf4j
@RestController
@RequestMapping("mined")
public class MineController {

    @Autowired
    private CustomerFeign customerFeign;

    @Autowired
    private ICustomerInfoService customerInfoService;

    @Autowired
    private ICustomerCardService customerCardService;

    @Autowired
    private ICustomerRelationService customerRelationService;

    @Autowired
    private WenXinService wenXinService;

    /**
     * 01、注册页面：调用security-interface中的CustomerFeign接口
     */
    @PostMapping("register")
            public ResponseResult<UserVO> register(@RequestBody CustomerVO customerVO) {
        UserVO userVO = customerFeign.registerUser(customerVO);
        userVO.setPassword("");
        return ResponseResultBuild.successBuild(userVO);
    }

    //03、重置密码：必须登录才能重置密码，必须是完成手机号码补充内容
    @PostMapping("reset-password")
        public ResponseResult<Boolean> resetPassword() {
        UserVO userVO = SubjectContent.getUserVO();
        return ResponseResultBuild.successBuild(customerInfoService.resetPassword(userVO));
    }

    /**
     * 07、我的关系-->tab_customer_relation
     */
    @PostMapping("my-relation")
        public ResponseResult<List<CustomerRelationVO>> myRelation() {
        UserVO userVO = SubjectContent.getUserVO();
        CustomerRelationVO relationVO = CustomerRelationVO.builder()
            .customerId(userVO.getId())
            .dataState(SuperConstant.DATA_STATE_0)
            .build();
        List<CustomerRelationVO> res = customerRelationService.myRelation(relationVO);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 根据关系字段获取对应的亲属
     *
     * @param fields
     */
    @PostMapping("my-relation-field/{relationgFields}")
            public ResponseResult<List<CustomerRelationVO>> myRelationsFields(@PathVariable("relationgFields") String fields) {
        CustomerRelationVO relationVO = CustomerRelationVO.builder().
                dataState(SuperConstant.DATA_STATE_0).
                customerId(SubjectContent.getUserVO().getId()).
                relations(customerRelationService.getRelations(fields)).
                build();
        List<CustomerRelationVO> res = customerRelationService.myRelation(relationVO);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 根据关系字段获取对应的亲属
     */
    @PostMapping("ocr-access")
        public ResponseResult<BaiduCloudTokenVO> myRelationsFields() {
        BaiduCloudTokenVO ocrToken = customerInfoService.getOcrToken(SubjectContent.getUserVO());
        return ResponseResultBuild.successBuild(ocrToken);
    }

    @Autowired
    IWarrantyService warrantyService;

    /***
     * @description 我的保单合同列表
     * @return 保单列表
     */
    @PostMapping("my-warrantys-nums")
        public ResponseResult<MyWarrantyInfoVO> myWarrantyNums(){
        MyWarrantyInfoVO res = warrantyService.myWarrantyNums(SubjectContent.getUserVO());
        return ResponseResultBuild.successBuild(res);
    }

    /***
     * @description 我的保单合同列表
     * @return 保单列表
     */
    @PostMapping("my-warrantys")
        public ResponseResult<List<WarrantyVO>> myWarrantyVOs(@RequestBody(required = false) CustomerRelationVO customerRelationVO){
        List<WarrantyVO> warrantyVOs = warrantyService.myWarrantyVOs(SubjectContent.getUserVO(),customerRelationVO);
        return ResponseResultBuild.successBuild(warrantyVOs);
    }

    /**
     * @Description 保单详情
     * @param warrantyId 保险合同ID
     * @return WarrantyVO
     */
    @PostMapping("detail/{warrantyId}")
            public ResponseResult<WarrantyVO> createWarranty(@PathVariable("warrantyId") String warrantyId) {
        WarrantyVO warrantyVOResult = warrantyService.findById(warrantyId);
        return ResponseResultBuild.successBuild(warrantyVOResult);
    }

    /**
     * 根据关系字段获取对应的亲属
     */
    @PostMapping("find-risk-solution")
        public ResponseResult<String> findRiskAndSolution() {
        String question = wenXinService.askQuestion(null);
        return ResponseResultBuild.successBuild(question);
    }

    /**
     * 银行卡列表
     */
    @PostMapping("bank-card-list")
        public ResponseResult<List<CustomerCardVO>> bankCardList() {
        CustomerCardVO customerCardVO = CustomerCardVO.builder().
            dataState(SuperConstant.DATA_STATE_0).
            customerId(String.valueOf(SubjectContent.getUserVO().getId())).
            build();
        List<CustomerCardVO> res = customerCardService.bankCardList(customerCardVO);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 添加银行卡
     */
    @PostMapping("bank-card")
        public ResponseResult<CustomerCardVO> saveBankCard(@RequestBody CustomerCardVO customerCardVO) {
        CustomerCardVO res = customerCardService.saveBankCard(customerCardVO);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 人脸识别认证
     */
    @PostMapping("face-check")
        public ResponseResult<Boolean> faceCheck() {
        Boolean res = customerInfoService.faceCheck();
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 身份证号存储
     */
    @PostMapping("id-card")
        public ResponseResult<CustomerInfoVO> idCard(@RequestBody CustomerInfoVO customerInfo) {
        CustomerInfoVO res = customerInfoService.idCard(customerInfo);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 身份证号存储
     */
    @PostMapping("id-card-info")
        public ResponseResult<CustomerInfoVO> idCardInfo() {
        CustomerInfoVO res = customerInfoService.idCardInfo();
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 修改默认使用银行卡
     */
    @PostMapping("default-bank-card/{customerCardId}")
        public ResponseResult<CustomerCardVO> defaultBankCard(@PathVariable("customerCardId") String customerCardId) {
        CustomerCardVO res = customerCardService.defaultBankCard(customerCardId);
        return ResponseResultBuild.successBuild(res);
    }

    /**
     * 解绑银行卡
     */
    @PostMapping("remove-bank-card")
        public ResponseResult<CustomerCardVO> removeBankCarrd(@RequestBody CustomerCardVO customerCardVO) {
        CustomerCardVO res = customerCardService.removeBankCard(customerCardVO);
        return ResponseResultBuild.successBuild(res);
    }
}
