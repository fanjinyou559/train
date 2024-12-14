package com.fjyedu.member.controller;

import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.member.req.PassengerSaveReq;
import com.fjyedu.member.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
    @Autowired
    private PassengerService passengerService;

    /**
     * 新增乘客信息
     * @param passengerSaveReq
     * @return
     */
    @PostMapping("save")
    public CommonResp save(@Valid @RequestBody PassengerSaveReq passengerSaveReq){
        passengerService.save(passengerSaveReq);
        return CommonResp.ok();
    }

}
