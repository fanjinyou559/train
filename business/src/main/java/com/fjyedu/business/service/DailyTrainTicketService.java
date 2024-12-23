package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainTicketQueryReq;
import com.fjyedu.business.req.DailyTrainTicketSaveReq;
import com.fjyedu.business.resp.DailyTrainTicketQueryResp;

public interface DailyTrainTicketService {
    /**
     * 新增
     * @param dailyTrainTicketSaveReq
     */
    void save(DailyTrainTicketSaveReq dailyTrainTicketSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<DailyTrainTicketQueryResp> queryList(DailyTrainTicketQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);
}
