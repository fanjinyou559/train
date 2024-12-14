package com.fjyedu.member.service;

import com.fjyedu.member.req.MemberLoginReq;
import com.fjyedu.member.req.MemberRegisterReq;
import com.fjyedu.member.req.MemberSendCodeReq;
import com.fjyedu.member.resp.MemberLoginResp;

public interface MemberService {
    int getCount();

    /**
     * 会员注册接口
     * @param req
     * @return
     */
    long register(MemberRegisterReq req);

    /**
     * 发送验证码
     * @param memberSendCodeReq
     */
    void sendCode(MemberSendCodeReq memberSendCodeReq);

    /**
     * 登录接口
     * @param req
     * @return
     */
    MemberLoginResp login(MemberLoginReq req);
}
