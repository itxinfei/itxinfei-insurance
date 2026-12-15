package com.itheima.bolee.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.bolee.framework.commons.basic.ResponseResult;
import com.itheima.bolee.framework.commons.utils.ResponseResultBuild;
import com.itheima.bolee.insurance.dto.BannerVO;
import com.itheima.bolee.insurance.service.IBannerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：响应接口
 */
@Slf4j
@RestController
@RequestMapping("banner")
public class BannerController {

    @Autowired
    IBannerService bannerService;

    /***
     * @description 多条件查询分页
     * @param bannerVO VO查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<BannerVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            @ApiOperationSupport(includeParameters = {"bannerVO.sortNo","bannerVO.url","bannerVO.bannerType"})
    public ResponseResult<Page<BannerVO>> findBannerVOPage(
                                    @RequestBody BannerVO bannerVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<BannerVO> bannerVOPage = bannerService.findPage(bannerVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(bannerVOPage);
    }

    /**
     * @Description 保存
     * @param bannerVO VO对象
     * @return BannerVO
     */
    @PutMapping
            @ApiOperationSupport(includeParameters = {"bannerVO.dataState","bannerVO.sortNo","bannerVO.url","bannerVO.bannerType"})
    public ResponseResult<BannerVO> createBanner(@RequestBody BannerVO bannerVO) {
        BannerVO bannerVOResult = bannerService.save(bannerVO);
        return ResponseResultBuild.successBuild(bannerVOResult);
    }

    /**
     * @Description 修改
     * @param bannerVO VO对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            @ApiOperationSupport(includeParameters = {"bannerVO.id","bannerVO.dataState","bannerVO.sortNo","bannerVO.url","bannerVO.bannerType"})
    public ResponseResult<Boolean> updateBanner(@RequestBody BannerVO bannerVO) {
        Boolean flag = bannerService.update(bannerVO);
        return ResponseResultBuild.successBuild(flag);
    }

    /**
     * @Description 删除
     * @param bannerVO 刪除条件：checkedIds 不可为空
     * @return
     */
    @DeleteMapping
            @ApiOperationSupport(includeParameters = {"bannerVO.checkedIds"})
    public ResponseResult<Boolean> deleteBanner(@RequestBody BannerVO bannerVO) {
        Boolean flag = bannerService.delete(bannerVO.getCheckedIds());
        return ResponseResultBuild.successBuild(flag);
    }

    /***
     * @description 多条件查询列表
     * @param bannerVO VO对象
     * @return List<BannerVO>
     */
    @PostMapping("list")
            @ApiOperationSupport(includeParameters = {"bannerVO.sortNo","bannerVO.url","bannerVO.bannerType"})
    public ResponseResult<List<BannerVO>> bannerList(@RequestBody BannerVO bannerVO) {
        List<BannerVO> bannerVOList = bannerService.findList(bannerVO);
        return ResponseResultBuild.successBuild(bannerVOList);
    }

}
