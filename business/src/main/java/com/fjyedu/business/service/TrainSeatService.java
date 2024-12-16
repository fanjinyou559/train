package com.fjyedu.business.service;

import com.fjyedu.business.domain.TrainSeat;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainSeatQueryReq;
import com.fjyedu.business.req.TrainSeatSaveReq;
import com.fjyedu.business.resp.TrainSeatQueryResp;

import java.util.List;

public interface TrainSeatService {
    /**
     * 新增
     * @param trainSeatSaveReq
     */
    void save(TrainSeatSaveReq trainSeatSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<TrainSeatQueryResp> queryList(TrainSeatQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 自动生成座位
     * @param trainCode
     */
    void genTrainSeat(String trainCode);

    /**
     * 根据车次查询座位信息
     * @param trainCode
     * @return
     */
    List<TrainSeat> selectByTrainCode(String trainCode);
}
