package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainQueryReq;
import com.fjyedu.business.req.DailyTrainSaveReq;
import com.fjyedu.business.resp.DailyTrainQueryResp;

import java.util.Date;

public interface DailyTrainService {
    /**
     * 新增
     * @param dailyTrainSaveReq
     */
    void save(DailyTrainSaveReq dailyTrainSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<DailyTrainQueryResp> queryList(DailyTrainQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 生成每日车次数据
     * @param date
     */
    void genDaily(Date date);
}
