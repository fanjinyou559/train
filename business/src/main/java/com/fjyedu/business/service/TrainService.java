package com.fjyedu.business.service;

import com.fjyedu.business.domain.Train;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainQueryReq;
import com.fjyedu.business.req.TrainSaveReq;
import com.fjyedu.business.resp.TrainQueryResp;

import java.util.List;

public interface TrainService {
    /**
     * 新增
     * @param trainSaveReq
     */
    void save(TrainSaveReq trainSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<TrainQueryResp> queryList(TrainQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    List<TrainQueryResp> queryAll();

    List<Train> selectAll();
}
