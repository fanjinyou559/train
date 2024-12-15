package com.fjyedu.${module}.controller.admin;

import com.fjyedu.common.context.LoginMemberContext;
import com.fjyedu.common.resp.CommonResp;
import com.fjyedu.common.resp.PageResp;
import com.fjyedu.${module}.req.${Domain}QueryReq;
import com.fjyedu.${module}.req.${Domain}SaveReq;
import com.fjyedu.${module}.resp.${Domain}QueryResp;
import com.fjyedu.${module}.service.${Domain}Service;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/${do_main}")
public class ${Domain}AdminController {

    @Autowired
    private ${Domain}Service ${domain}Service;

    @PostMapping("/save")
    public CommonResp<Object> save(@Valid @RequestBody ${Domain}SaveReq req) {
        ${domain}Service.save(req);
        return new CommonResp<>();
    }

    @GetMapping("/query-list")
    public CommonResp<PageResp<${Domain}QueryResp>> queryList(@Valid ${Domain}QueryReq req) {
        PageResp<${Domain}QueryResp> list = ${domain}Service.queryList(req);
        return new CommonResp<>(list);
    }

    @DeleteMapping("/delete/{id}")
    public CommonResp<Object> delete(@PathVariable Long id) {
        ${domain}Service.delete(id);
        return new CommonResp<>();
    }

}
