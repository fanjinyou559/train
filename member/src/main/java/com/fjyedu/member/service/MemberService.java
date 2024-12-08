package com.fjyedu.member.service;

import com.fjyedu.member.req.MemberRegisterReq;

public interface MemberService {
    int getCount();

    /**
     * 会员注册接口
     * @param req
     * @return
     */
    long register(MemberRegisterReq req);
}
