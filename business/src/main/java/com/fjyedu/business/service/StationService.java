package com.fjyedu.business.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.StationQueryReq;
import com.fjyedu.business.req.StationSaveReq;
import com.fjyedu.business.resp.StationQueryResp;

import java.util.List;

public interface StationService {
    /**
     * 新增
     * @param stationSaveReq
     */
    void save(StationSaveReq stationSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<StationQueryResp> queryList(StationQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    List<StationQueryResp> queryAll();
}
