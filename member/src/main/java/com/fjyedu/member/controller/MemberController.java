package com.fjyedu.member.controller;

import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.member.req.MemberLoginReq;
import com.fjyedu.member.req.MemberRegisterReq;
import com.fjyedu.member.req.MemberSendCodeReq;
import com.fjyedu.member.resp.MemberLoginResp;
import com.fjyedu.member.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/count")
    public int getCount(){
        return memberService.getCount();
    }

    @PostMapping("/register")
    public CommonResp<Long> register(@Valid MemberRegisterReq req) {
        long register = memberService.register(req);
        return CommonResp.ok(register);
    }

    @PostMapping("/send-code")
    public CommonResp sendCode(@Valid @RequestBody MemberSendCodeReq memberSendCodeReq){
        memberService.sendCode(memberSendCodeReq);
        return CommonResp.ok();
    }

    @PostMapping("/login")
    public CommonResp<MemberLoginResp> login(@Valid @RequestBody MemberLoginReq req) {
        MemberLoginResp resp = memberService.login(req);
        return CommonResp.ok(resp);
    }


}
