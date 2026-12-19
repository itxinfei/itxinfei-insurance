package com.itxinfei.insurance.security.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.security.PostVO;
import com.itxinfei.insurance.framework.commons.enums.security.DeptEnum;
import com.itxinfei.insurance.framework.commons.enums.security.PostEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.security.service.IPostService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description：岗位前端控制器
 */
@Slf4j
@RestController
@RequestMapping("post")
public class PostController {

    @Autowired
    IPostService postService;

    /***
     * @description 多条件查询岗位分页列表
     * @param postVO 岗位Vo查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return: Page<PostVO>
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<PostVO>> findPostVOPage(
                                    @RequestBody PostVO postVO,
                                    @PathVariable("pageNum") int pageNum,
                                    @PathVariable("pageSize") int pageSize) {
        Page<PostVO> postVOPage = postService.findPostPage(postVO, pageNum, pageSize);
        return ResponseResultBuild.build(PostEnum.SUCCEED,postVOPage);
    }

    /**
     * @Description 保存岗位
     * @param postVO 岗位Vo对象
     * @return PostVO
     */
    @PutMapping
            public ResponseResult<PostVO> createPost(@RequestBody PostVO postVO) {
        PostVO postVOResult = postService.createPost(postVO);
        return ResponseResultBuild.build(PostEnum.SUCCEED,postVOResult);
    }

    /**
     * @Description 修改岗位
     * @param postVO 岗位Vo对象
     * @return Boolean 是否修改成功
     */
    @PatchMapping
            public ResponseResult<Boolean> updatePost(@RequestBody PostVO postVO) {
        Boolean flag = postService.updatePost(postVO);
        return ResponseResultBuild.build(PostEnum.SUCCEED,flag);
    }

    /***
     * @description 多条件查询岗位列表
     * @param postVO 岗位Vo对象
     * @return List<PostVO>
     */
    @PostMapping("list")
            public ResponseResult<List<PostVO>> postList(@RequestBody PostVO postVO) {
        List<PostVO> postVOList = postService.findPostList(postVO);
        return ResponseResultBuild.build(PostEnum.SUCCEED,postVOList);
    }

}
