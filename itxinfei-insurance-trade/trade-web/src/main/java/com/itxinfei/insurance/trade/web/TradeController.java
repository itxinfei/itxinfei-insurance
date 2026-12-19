package com.itxinfei.insurance.trade.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.insurance.framework.commons.basic.ResponseResult;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import com.itxinfei.insurance.framework.commons.enums.basic.BaseEnum;
import com.itxinfei.insurance.framework.commons.utils.ResponseResultBuild;
import com.itxinfei.insurance.trade.face.TradeFace;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName TradeFace.java
 * @Description 交易Face接口
 */
@RequestMapping("trade")
@RestController
public class TradeController {

    @Autowired
    TradeFace tradeFace;

    /**
     * @Description 账单明细
     * @param tradeVO 查询条件
     * @return
     */
    @PostMapping("page/{pageNum}/{pageSize}")
            public ResponseResult<Page<TradeVO>> findTradeVOPage(
            @RequestBody TradeVO tradeVO,
            @PathVariable("pageNum") int pageNum,
            @PathVariable("pageSize") int pageSize) {
        Page<TradeVO> page = tradeFace.findTradeVOPage(tradeVO, pageNum, pageSize);
        return ResponseResultBuild.build(BaseEnum.SUCCEED,page);
    }
}
