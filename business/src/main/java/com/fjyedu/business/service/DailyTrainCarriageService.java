package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainCarriageQueryReq;
import com.fjyedu.business.req.DailyTrainCarriageSaveReq;
import com.fjyedu.business.resp.DailyTrainCarriageQueryResp;

import java.util.Date;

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

    /**
     * 生成每日车厢数据
     * @param date
     * @param trainCode
     */
    void genDaily(Date date, String trainCode);
}
