package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainStationQueryReq;
import com.fjyedu.business.req.DailyTrainStationSaveReq;
import com.fjyedu.business.resp.DailyTrainStationQueryResp;

import java.util.Date;

public interface DailyTrainStationService {
    /**
     * 新增
     * @param dailyTrainStationSaveReq
     */
    void save(DailyTrainStationSaveReq dailyTrainStationSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<DailyTrainStationQueryResp> queryList(DailyTrainStationQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 根据日期和车次生成车站数据
     * @param date
     * @param trainCode
     */
    void genDaily(Date date, String trainCode);
}
