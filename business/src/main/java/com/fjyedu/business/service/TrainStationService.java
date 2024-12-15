package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainStationQueryReq;
import com.fjyedu.business.req.TrainStationSaveReq;
import com.fjyedu.business.resp.TrainStationQueryResp;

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
}
