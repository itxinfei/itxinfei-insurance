package com.itxinfei.insurance.insurance.mapper;

import com.itxinfei.insurance.insurance.dto.SickVO;
import com.itxinfei.insurance.insurance.pojo.Sick;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Description：疾病表Mapper接口
 */
@Mapper
public interface SickMapper extends BaseMapper<Sick> {

}
