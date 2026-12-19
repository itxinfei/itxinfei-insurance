package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.basic.TreeVO;
import com.itxinfei.insurance.framework.commons.dto.security.MenuVO;
import com.itxinfei.insurance.framework.commons.dto.security.ResourceVO;
import com.itxinfei.insurance.framework.commons.enums.security.DeptEnum;
import com.itxinfei.insurance.framework.commons.enums.security.ResourceEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.security.service.IResourceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：资源前端控制器
 */
@Slf4j
@RestController
@RequestMapping("resource")
public class ResourceController {

    @Autowired
    IResourceService resourceService;

    /***
     * @description 多条件资源分页查询
     * @param resourceVO 资源Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<ResourceVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<ResourceVO>> findResourceVOPage(
                                    @RequestBody ResourceVO resourceVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<ResourceVO> resourceVOPage = resourceService.findResourcePage(resourceVO, pageNum, pageSize);
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,resourceVOPage);
    }

    /**
     * @Description 保存资源
     * @param resourceVO 资源Vo对象
     * @return ResourceVO
     */
    @PutMapping
            public ResponseResult<ResourceVO> createResource(@RequestBody ResourceVO resourceVO) {
        ResourceVO resourceVOResult = resourceService.createResource(resourceVO);
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,resourceVOResult);
    }

    /**
     * @Description 修改资源
     * @param resourceVO 资源Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updateResource(@RequestBody ResourceVO resourceVO) {
        Boolean flag = resourceService.updateResource(resourceVO);
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询资源列表
     * @param resourceVO 资源Vo对象
     * @return List<ResourceVO>
     */
    @PostMapping("list")
            public ResponseResult<List<ResourceVO>> resourceList(@RequestBody ResourceVO resourceVO) {
        List<ResourceVO> resourceVOList = resourceService.findResourceList(resourceVO);
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,resourceVOList);
    }

    /**
     * @Description 资源树形
     * @param resourceVO 资源对象
     * @return
     */
    @PostMapping("tree")
            public ResponseResult<TreeVO> resourceTreeVO(@RequestBody ResourceVO resourceVO) {
        TreeVO treeVO = resourceService.resourceTreeVO(resourceVO.getParentResourceNo(), resourceVO.getCheckedResourceNos());
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,treeVO);
    }

    /**
     * @Description 左侧菜单
     * @return
     */
    @PostMapping("menus/{systemCode}")
            public ResponseResult<List<MenuVO>> menus(@PathVariable("systemCode") String systemCode) {
        List<MenuVO> menus = resourceService.menus(systemCode);
        return ResponseResultBuild.build(ResourceEnum.SUCCEED,menus);
    }

}