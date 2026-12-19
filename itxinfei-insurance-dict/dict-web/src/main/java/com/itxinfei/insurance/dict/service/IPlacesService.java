package com.itxinfei.insurance.dict.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.insurance.dict.pojo.Places;
import com.itxinfei.insurance.framework.commons.constant.dict.PlacesCacheConstant;
import com.itxinfei.insurance.framework.commons.dto.dict.PlacesVO;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

/**
 * @Description：地方表 服务类
 */
public interface IPlacesService extends IService<Places> {

    /***
     * @description 查询下级
     * @param parentId
     * @return:  List<Places>
     */
    List<PlacesVO> findPlacesVOListByParentId(Long parentId);

}
