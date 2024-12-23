package com.fjyedu.business.service;

import com.fjyedu.business.domain.DailyTrain;
import com.fjyedu.business.domain.DailyTrainTicket;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.DailyTrainTicketQueryReq;
import com.fjyedu.business.req.DailyTrainTicketSaveReq;
import com.fjyedu.business.resp.DailyTrainTicketQueryResp;

import java.util.Date;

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

    /**
     * 生成指定日期的余票信息
     * @param dailyTrain
     * @param date
     * @param trainCode
     */
    public void genDaily(DailyTrain dailyTrain, Date date, String trainCode);

    /**
     * 根据唯一键查询车票信息
     * @param date
     * @param trainCode
     * @param start
     * @param end
     * @return
     */
    public DailyTrainTicket selectByUnique(Date date, String trainCode, String start, String end);
}
