package com.itxinfei.insurance.security.feign;

import com.itxinfei.insurance.framework.commons.dto.security.*;
import com.itxinfei.insurance.framework.commons.utils.BeanConv;
import com.itxinfei.insurance.security.service.IAuthChannelService;
import com.itxinfei.insurance.security.service.IResourceService;
import com.itxinfei.insurance.security.service.IRoleService;
import com.itxinfei.insurance.security.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName AuthChannelFeignController.java
 * @Description 授权三方表Mapper接口
 */
@RestController
@RequestMapping("auth-channel-feign")
@Slf4j
public class AuthChannelFeignController {

    @Autowired
    IAuthChannelService authChannelService;

    /**
     * @Description 按企业编号和配置类型查询对应的企业信息
     * @param companyNo 企业编号
     * @return
     */
            @PostMapping("find-auth-channel/{companyNo}/{channelLabel}")
    public AuthChannelVO findAuthChannelByCompanyNoAndChannelLabel(@PathVariable("companyNo") String companyNo,
               @PathVariable("channelLabel") String channelLabel){
        return authChannelService.findAuthChannelByCompanyNoAndChannelLabel(companyNo,channelLabel);
    }
}
