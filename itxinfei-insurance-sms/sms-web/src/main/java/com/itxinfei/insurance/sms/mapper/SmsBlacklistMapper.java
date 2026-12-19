package com.itxinfei.insurance.sms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.insurance.sms.pojo.SmsBlacklist;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Description：黑名单表Mapper接口
 */
@Mapper
public interface SmsBlacklistMapper extends BaseMapper<SmsBlacklist> {

}
