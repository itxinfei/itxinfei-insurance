package com.itxinfei.insurance.points.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.points.mapper.DauTimeMapper;
import com.itxinfei.insurance.points.pojo.DauTime;
import com.itxinfei.insurance.points.service.IDauTimeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description：用户活跃数时段服务接口实现类
 */
@Slf4j
@Service
public class DauTimeServiceImpl extends ServiceImpl<DauTimeMapper, DauTime> implements IDauTimeService {

}
