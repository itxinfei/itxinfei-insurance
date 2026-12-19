package com.itxinfei.insurance.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.insurance.dto.WarrantyVO;
import com.itxinfei.insurance.insurance.service.IWarrantyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：保险合同响应接口
 */
@Slf4j
@RestController
@RequestMapping("warranty")
public class WarrantyController {

    @Autowired
    IWarrantyService warrantyService;

    /***
     * @description 多条件查询保险合同分页
     * @param warrantyVO 保险合同VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<WarrantyVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
    public ResponseResult<Page<WarrantyVO>> findWarrantyVOPage(
                                    @RequestBody WarrantyVO warrantyVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<WarrantyVO> warrantyVOPage = warrantyService.findPage(warrantyVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(warrantyVOPage);
    }

    /**
     * @Description 保存保险合同
     * @param warrantyVO 保险合同VO对象
     * @return WarrantyVO
     */
    @PutMapping
    public ResponseResult<WarrantyVO> createWarranty(@RequestBody WarrantyVO warrantyVO) {
        WarrantyVO warrantyVOResult = warrantyService.save(warrantyVO);
        return ResponseResultBuild.successBuild(warrantyVOResult);
    }

    /**
     * @Description 修改保险合同
     * @param warrantyVO 保险合同VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
    public ResponseResult<Boolean> updateWarranty(@RequestBody WarrantyVO warrantyVO) {
        Boolean flag = warrantyService.update(warrantyVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除保险合同
     * @param warrantyVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
    public ResponseResult<Boolean> deleteWarranty(@RequestBody WarrantyVO warrantyVO) {
        Boolean flag = warrantyService.delete(warrantyVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询保险合同列表
     * @param warrantyVO 保险合同VO对象
     * @return List<WarrantyVO>
     */
    @PostMapping("list")
    public ResponseResult<List<WarrantyVO>> warrantyList(@RequestBody WarrantyVO warrantyVO) {
        List<WarrantyVO> warrantyVOList = warrantyService.findList(warrantyVO);
        return ResponseResultBuild.successBuild(warrantyVOList);
    }

    /***
     * @description 核保补发
     * @return List<WarrantyVO>
     */
    @PostMapping("send-check-info")
        public ResponseResult<Boolean> sendCheckInfo() {
        warrantyService.sendCheckInfo();
        return ResponseResultBuild.successBuild(true);
    }

    /***
     * @description 保批补发
     * @return List<WarrantyVO>
     */
    @PostMapping("send-approve-info")
        public ResponseResult<Boolean> sendApproveInfo() {
        warrantyService.sendApproveInfo();
        return ResponseResultBuild.successBuild(true);
    }

    /**
     * @Description 查询保险合同
     * @param warrantyId 保险合同ID
     * @return WarrantyVO
     */
    @PostMapping("detail/{warrantyId}")
            public ResponseResult<WarrantyVO> createWarranty(@PathVariable("warrantyId") String warrantyId) {
        WarrantyVO warrantyVOResult = warrantyService.findById(warrantyId);
        return ResponseResultBuild.successBuild(warrantyVOResult);
    }
}
