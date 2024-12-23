package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainSeatQueryReq;
import com.fjyedu.business.req.DailyTrainSeatSaveReq;
import com.fjyedu.business.resp.DailyTrainSeatQueryResp;

import java.util.Date;

public interface DailyTrainSeatService {
    /**
     * 新增
     * @param dailyTrainSeatSaveReq
     */
    void save(DailyTrainSeatSaveReq dailyTrainSeatSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<DailyTrainSeatQueryResp> queryList(DailyTrainSeatQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 生成每日车次座位信息
     * @param date
     * @param trainCode
     */
    void genDaily(Date date, String trainCode);

    /**
     * 根据车次座位类型查询座位数量
     * @param date
     * @param trainCode
     * @param seatType
     * @return
     */
    public int countSeat(Date date, String trainCode, String seatType);
}
