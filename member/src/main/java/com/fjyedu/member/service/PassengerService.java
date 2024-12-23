package com.fjyedu.member.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.member.req.PassengerQueryReq;
import com.fjyedu.member.req.PassengerSaveReq;
import com.fjyedu.member.resp.PassengerQueryResp;

import java.util.List;

public interface PassengerService {
    /**
     * 新增乘客信息
     * @param passengerSaveReq
     */
    void save(PassengerSaveReq passengerSaveReq);

    /**
     * 分页查询乘客列表
     * @param req
     * @return
     */
    PageResp<PassengerQueryResp> queryList(PassengerQueryReq req);

    /**
     * 删除乘客
     * @param id
     * @return
     */
    void delete(Long id);

    /**
     * 查询乘车人
     * @return
     */
    List<PassengerQueryResp> queryMine();
}
