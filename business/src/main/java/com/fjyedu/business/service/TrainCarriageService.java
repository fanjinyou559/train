package com.fjyedu.business.service;

import com.fjyedu.business.domain.TrainCarriage;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainCarriageQueryReq;
import com.fjyedu.business.req.TrainCarriageSaveReq;
import com.fjyedu.business.resp.TrainCarriageQueryResp;

import java.util.List;

public interface TrainCarriageService {
    /**
     * 新增
     * @param trainCarriageSaveReq
     */
    void save(TrainCarriageSaveReq trainCarriageSaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<TrainCarriageQueryResp> queryList(TrainCarriageQueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 查找当前车次下的所有的车厢
     * @param trainCode
     * @return
     */
    List<TrainCarriage> selectByTrainCode(String trainCode);
}
