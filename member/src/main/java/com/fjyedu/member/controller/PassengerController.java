package com.fjyedu.member.controller;

import com.fjyedu.common.context.LoginMemberContext;
import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.member.req.PassengerQueryReq;
import com.fjyedu.member.req.PassengerSaveReq;
import com.fjyedu.member.resp.PassengerQueryResp;
import com.fjyedu.member.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    /**
     * 分页查询乘客列表
     * @param req
     * @return
     */
    @GetMapping("/query-list")
    public CommonResp<PageResp<PassengerQueryResp>> queryList(@Valid PassengerQueryReq req) {
        req.setMemberId(LoginMemberContext.getId());
        PageResp<PassengerQueryResp> list = passengerService.queryList(req);
        return new CommonResp<>(list);
    }

    /**
     * 删除乘客
     * @param id
     * @return
     */
    @DeleteMapping("/delete/{id}")
    public CommonResp delete(@PathVariable Long id) {
        passengerService.delete(id);
        return CommonResp.ok();
    }

    /**
     * 查询乘车人
     * @return
     */
    @GetMapping("/query-mine")
    public CommonResp<List<PassengerQueryResp>> queryMine() {
        List<PassengerQueryResp> list = passengerService.queryMine();
        return new CommonResp<>(list);
    }

}
