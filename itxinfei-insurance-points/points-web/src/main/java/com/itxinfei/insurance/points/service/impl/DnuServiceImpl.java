package com.itxinfei.insurance.points.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.points.mapper.DnuMapper;
import com.itxinfei.insurance.points.pojo.Dnu;
import com.itxinfei.insurance.points.service.IDnuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description：用户日活跃数服务实现类
 */
@Slf4j
@Service
public class DnuServiceImpl extends ServiceImpl<DnuMapper, Dnu> implements IDnuService {

}
