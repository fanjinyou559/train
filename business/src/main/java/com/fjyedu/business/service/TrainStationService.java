package com.fjyedu.business.service;

import com.fjyedu.business.domain.TrainStation;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainStationQueryReq;
import com.fjyedu.business.req.TrainStationSaveReq;
import com.fjyedu.business.resp.TrainStationQueryResp;

import java.util.List;

public interface TrainStationService {
    /**
     * 新增
     * @param trainStationSaveReq
     */
    void save(TrainStationSaveReq trainStationSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<TrainStationQueryResp> queryList(TrainStationQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 根据车次编号查询车站
     * @param trainCode
     * @return
     */
    List<TrainStation> selectByTrainCode(String trainCode);
}
