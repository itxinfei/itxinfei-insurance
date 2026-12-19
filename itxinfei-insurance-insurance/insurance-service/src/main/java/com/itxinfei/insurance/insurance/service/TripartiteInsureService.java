package com.itxinfei.insurance.insurance.service;

import com.itxinfei.insurance.dto.ResponseDTO;
import com.itxinfei.insurance.framework.commons.dto.external.TripartiteInsureDTO;
import com.itxinfei.insurance.insurance.dto.WarrantyVO;

/**
 * 三方接口提供的Service
 */
public interface TripartiteInsureService {

    /***
     * @description 三方投保接口
     *
     * @param warrantyVO
     * @return
     */
    ResponseDTO insure(WarrantyVO warrantyVO);
}
