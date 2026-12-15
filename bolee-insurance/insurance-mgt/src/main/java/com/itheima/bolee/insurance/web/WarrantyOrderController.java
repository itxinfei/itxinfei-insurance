package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.WarrantyOrderVO;
import com.itheima.bolee.insurance.service.IWarrantyOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：合同订单响应接口
 */
@Slf4j
@RestController
@RequestMapping("warranty-order")
public class WarrantyOrderController {

    @Autowired
    IWarrantyOrderService warrantyOrderService;

    /***
     * @description 多条件查询合同订单分页
     * @param warrantyOrderVO 合同订单VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<WarrantyOrderVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"warrantyOrderVO.orderNo","warrantyOrderVO.warrantyNo","warrantyOrderVO.periods","warrantyOrderVO.currentPeriod","warrantyOrderVO.premium","warrantyOrderVO.scheduleTime","warrantyOrderVO.actualTime","warrantyOrderVO.graceTime","warrantyOrderVO.revivalTime","warrantyOrderVO.orderState","warrantyOrderVO.sortNo","warrantyOrderVO.companyNo","warrantyOrderVO.tradingChannel"})
    public ResponseResult<Page<WarrantyOrderVO>> findWarrantyOrderVOPage(
                                    @RequestBody WarrantyOrderVO warrantyOrderVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<WarrantyOrderVO> warrantyOrderVOPage = warrantyOrderService.findPage(warrantyOrderVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(warrantyOrderVOPage);
    }

    /**
     * @Description 保存合同订单
     * @param warrantyOrderVO 合同订单VO对象
     * @return WarrantyOrderVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"warrantyOrderVO.dataState","warrantyOrderVO.orderNo","warrantyOrderVO.warrantyNo","warrantyOrderVO.periods","warrantyOrderVO.currentPeriod","warrantyOrderVO.premium","warrantyOrderVO.scheduleTime","warrantyOrderVO.actualTime","warrantyOrderVO.graceTime","warrantyOrderVO.revivalTime","warrantyOrderVO.orderState","warrantyOrderVO.sortNo","warrantyOrderVO.companyNo","warrantyOrderVO.tradingChannel"})
    public ResponseResult<WarrantyOrderVO> createWarrantyOrder(@RequestBody WarrantyOrderVO warrantyOrderVO) {
        WarrantyOrderVO warrantyOrderVOResult = warrantyOrderService.save(warrantyOrderVO);
        return ResponseResultBuild.successBuild(warrantyOrderVOResult);
    }

    /**
     * @Description 修改合同订单
     * @param warrantyOrderVO 合同订单VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"warrantyOrderVO.id","warrantyOrderVO.dataState","warrantyOrderVO.orderNo","warrantyOrderVO.warrantyNo","warrantyOrderVO.periods","warrantyOrderVO.currentPeriod","warrantyOrderVO.premium","warrantyOrderVO.scheduleTime","warrantyOrderVO.actualTime","warrantyOrderVO.graceTime","warrantyOrderVO.revivalTime","warrantyOrderVO.orderState","warrantyOrderVO.sortNo","warrantyOrderVO.companyNo","warrantyOrderVO.tradingChannel"})
    public ResponseResult<Boolean> updateWarrantyOrder(@RequestBody WarrantyOrderVO warrantyOrderVO) {
        Boolean flag = warrantyOrderService.update(warrantyOrderVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除合同订单
     * @param warrantyOrderVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"warrantyOrderVO.checkedIds"})
    public ResponseResult<Boolean> deleteWarrantyOrder(@RequestBody WarrantyOrderVO warrantyOrderVO) {
        Boolean flag = warrantyOrderService.delete(warrantyOrderVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询合同订单列表
     * @param warrantyOrderVO 合同订单VO对象
     * @return List<WarrantyOrderVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"warrantyOrderVO.orderNo","warrantyOrderVO.warrantyNo","warrantyOrderVO.periods","warrantyOrderVO.currentPeriod","warrantyOrderVO.premium","warrantyOrderVO.scheduleTime","warrantyOrderVO.actualTime","warrantyOrderVO.graceTime","warrantyOrderVO.revivalTime","warrantyOrderVO.orderState","warrantyOrderVO.sortNo","warrantyOrderVO.companyNo","warrantyOrderVO.tradingChannel"})
    public ResponseResult<List<WarrantyOrderVO>> warrantyOrderList(@RequestBody WarrantyOrderVO warrantyOrderVO) {
        List<WarrantyOrderVO> warrantyOrderVOList = warrantyOrderService.findList(warrantyOrderVO);
        return ResponseResultBuild.successBuild(warrantyOrderVOList);
    }

}
