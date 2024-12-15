package com.fjyedu.business.controller.admin;

import com.fjyedu.common.context.LoginMemberContext;
import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainCarriageQueryReq;
import com.fjyedu.business.req.TrainCarriageSaveReq;
import com.fjyedu.business.resp.TrainCarriageQueryResp;
import com.fjyedu.business.service.TrainCarriageService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/train-carriage")
public class TrainCarriageAdminController {

    @Autowired
    private TrainCarriageService trainCarriageService;

    @PostMapping("/save")
    public CommonResp<Object> save(@Valid @RequestBody TrainCarriageSaveReq req) {
        trainCarriageService.save(req);
        return new CommonResp<>();
    }

    @GetMapping("/query-list")
    public CommonResp<PageResp<TrainCarriageQueryResp>> queryList(@Valid TrainCarriageQueryReq req) {
        PageResp<TrainCarriageQueryResp> list = trainCarriageService.queryList(req);
        return new CommonResp<>(list);
    }

    @DeleteMapping("/delete/{id}")
    public CommonResp<Object> delete(@PathVariable Long id) {
        trainCarriageService.delete(id);
        return new CommonResp<>();
    }

}
