package com.itxinfei.insurance.points.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.insurance.points.mapper.DauMapper;
import com.itxinfei.insurance.points.pojo.Dau;
import com.itxinfei.insurance.points.service.IDauService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description：用户日活跃数服务实现类
 */
@Slf4j
@Service
public class DauServiceImpl extends ServiceImpl<DauMapper, Dau> implements IDauService {

}
