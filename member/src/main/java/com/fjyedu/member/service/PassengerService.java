package com.fjyedu.member.service;

import com.fjyedu.member.req.PassengerSaveReq;

public interface PassengerService {
    /**
     * 新增乘客信息
     * @param passengerSaveReq
     */
    void save(PassengerSaveReq passengerSaveReq);
}
