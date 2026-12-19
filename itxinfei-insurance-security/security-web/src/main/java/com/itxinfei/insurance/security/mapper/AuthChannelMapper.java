package com.itxinfei.insurance.security.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.insurance.security.pojo.AuthChannel;
import com.itxinfei.insurance.security.pojo.Customer;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Description：授权三方表Mapper接口
 */
@Mapper
public interface AuthChannelMapper extends BaseMapper<AuthChannel> {

}
