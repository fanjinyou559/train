package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainCarriageQueryReq;
import com.fjyedu.business.req.DailyTrainCarriageSaveReq;
import com.fjyedu.business.resp.DailyTrainCarriageQueryResp;

public interface DailyTrainCarriageService {
    /**
     * 新增
     * @param dailyTrainCarriageSaveReq
     */
    void save(DailyTrainCarriageSaveReq dailyTrainCarriageSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<DailyTrainCarriageQueryResp> queryList(DailyTrainCarriageQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);
}
