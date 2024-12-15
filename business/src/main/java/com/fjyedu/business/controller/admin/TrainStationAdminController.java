package com.fjyedu.business.controller.admin;

import com.fjyedu.common.context.LoginMemberContext;
import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.business.req.TrainStationQueryReq;
import com.fjyedu.business.req.TrainStationSaveReq;
import com.fjyedu.business.resp.TrainStationQueryResp;
import com.fjyedu.business.service.TrainStationService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/train-station")
public class TrainStationAdminController {

    @Autowired
    private TrainStationService trainStationService;

    @PostMapping("/save")
    public CommonResp<Object> save(@Valid @RequestBody TrainStationSaveReq req) {
        trainStationService.save(req);
        return new CommonResp<>();
    }

    @GetMapping("/query-list")
    public CommonResp<PageResp<TrainStationQueryResp>> queryList(@Valid TrainStationQueryReq req) {
        PageResp<TrainStationQueryResp> list = trainStationService.queryList(req);
        return new CommonResp<>(list);
    }

    @DeleteMapping("/delete/{id}")
    public CommonResp<Object> delete(@PathVariable Long id) {
        trainStationService.delete(id);
        return new CommonResp<>();
    }

}
