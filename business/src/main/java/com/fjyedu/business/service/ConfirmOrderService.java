package com.fjyedu.business.service;

import com.fjyedu.business.req.ConfirmOrderDoReq;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.ConfirmOrderQueryReq;
import com.fjyedu.business.req.ConfirmOrderSaveReq;
import com.fjyedu.business.resp.ConfirmOrderQueryResp;

public interface ConfirmOrderService {
    /**
     * 新增
     * @param confirmOrderSaveReq
     */
    void save(ConfirmOrderSaveReq confirmOrderSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<ConfirmOrderQueryResp> queryList(ConfirmOrderQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 确认订单接口
     * @param req
     */
    void doConfirm(ConfirmOrderDoReq req);
}
