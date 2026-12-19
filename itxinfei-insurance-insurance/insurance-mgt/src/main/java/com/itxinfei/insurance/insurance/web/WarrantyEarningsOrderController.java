package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.WarrantyEarningsOrderVO;
import com.itxinfei.insurance.insurance.service.IWarrantyEarningsOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：给付计划订单响应接口
 */
@Slf4j
@RestController
@RequestMapping("warranty-earnings-order")
public class WarrantyEarningsOrderController {

    @Autowired
    IWarrantyEarningsOrderService warrantyEarningsOrderService;

    /***
     * @description 多条件查询给付计划订单分页
     * @param warrantyEarningsOrderVO 给付计划订单VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<WarrantyEarningsOrderVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<WarrantyEarningsOrderVO>> findWarrantyEarningsOrderVOPage(
                                    @RequestBody WarrantyEarningsOrderVO warrantyEarningsOrderVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<WarrantyEarningsOrderVO> warrantyEarningsOrderVOPage = warrantyEarningsOrderService.findPage(warrantyEarningsOrderVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(warrantyEarningsOrderVOPage);
    }

    /**
     * @Description 保存给付计划订单
     * @param warrantyEarningsOrderVO 给付计划订单VO对象
     * @return WarrantyEarningsOrderVO
     */
    @PutMapping
    public ResponseResult<WarrantyEarningsOrderVO> createWarrantyEarningsOrder(@RequestBody WarrantyEarningsOrderVO warrantyEarningsOrderVO) {
        WarrantyEarningsOrderVO warrantyEarningsOrderVOResult = warrantyEarningsOrderService.save(warrantyEarningsOrderVO);
        return ResponseResultBuild.successBuild(warrantyEarningsOrderVOResult);
    }

    /**
     * @Description 修改给付计划订单
     * @param warrantyEarningsOrderVO 给付计划订单VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateWarrantyEarningsOrder(@RequestBody WarrantyEarningsOrderVO warrantyEarningsOrderVO) {
        Boolean flag = warrantyEarningsOrderService.update(warrantyEarningsOrderVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除给付计划订单
     * @param warrantyEarningsOrderVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteWarrantyEarningsOrder(@RequestBody WarrantyEarningsOrderVO warrantyEarningsOrderVO) {
        Boolean flag = warrantyEarningsOrderService.delete(warrantyEarningsOrderVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询给付计划订单列表
     * @param warrantyEarningsOrderVO 给付计划订单VO对象
     * @return List<WarrantyEarningsOrderVO>
     */
    @PostMapping("list")
    public ResponseResult<List<WarrantyEarningsOrderVO>> warrantyEarningsOrderList(@RequestBody WarrantyEarningsOrderVO warrantyEarningsOrderVO) {
        List<WarrantyEarningsOrderVO> warrantyEarningsOrderVOList = warrantyEarningsOrderService.findList(warrantyEarningsOrderVO);
        return ResponseResultBuild.successBuild(warrantyEarningsOrderVOList);
    }

}
