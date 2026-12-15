package com.itheima.bolee.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.dto.basic.TreeVO;
import com.itheima.bolee.framework.commons.dto.security.DeptVO;
import com.itheima.bolee.framework.commons.enums.security.DeptEnum;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.security.service.IDeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：部门前端控制器
 */
@Slf4j
@RestController
@RequestMapping("dept")
public class DeptController {

    @Autowired
    IDeptService deptService;

    /***
     * @description 多条件查询部门分页列表
     * @param deptVO 部门Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<DeptVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<DeptVO>> findDeptVOPage(
                                    @RequestBody DeptVO deptVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<DeptVO> deptVOPage = deptService.findDeptPage(deptVO, pageNum, pageSize);
        return ResponseResultBuild.build(DeptEnum.SUCCEED,deptVOPage);
    }

    /**
     * @Description 保存部门
     * @param deptVO 部门Vo对象
     * @return DeptVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters ={"deptVO.parentDeptNo",
          "deptVO.deptName","deptVO.sortNo","deptVO.updateBy","deptVO.createBy"} )
    public ResponseResult<DeptVO> createDept(@RequestBody DeptVO deptVO) {
        DeptVO deptVOResult = deptService.createDept(deptVO);
        return ResponseResultBuild.build(DeptEnum.SUCCEED,deptVOResult);
    }

    /**
     * @Description 修改部门
     * @param deptVO 部门Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateDept(@RequestBody DeptVO deptVO) {
        Boolean flag = deptService.updateDept(deptVO);
        return ResponseResultBuild.build(DeptEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询部门列表
     * @param deptVO 部门Vo对象
     * @return List<DeptVO>
     */
    @PostMapping("list")
            public ResponseResult<List<DeptVO>> deptList(@RequestBody DeptVO deptVO) {
        List<DeptVO> deptVOList = deptService.findDeptList(deptVO);
        return ResponseResultBuild.build(DeptEnum.SUCCEED,deptVOList);
    }

    /**
     * @Description 组织部门树形
     * @param deptVO 组织部门对象
     * @return
     */
    @PostMapping("tree")
            public ResponseResult<TreeVO> deptTreeVO(@RequestBody DeptVO deptVO) {
        TreeVO treeVO = deptService.deptTreeVO(deptVO.getParentDeptNo(),deptVO.getCheckedDeptNos());
        return ResponseResultBuild.build(DeptEnum.SUCCEED,treeVO);
    }

}
