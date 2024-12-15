package com.fjyedu.${module}.service;

import com.fjyedu.common.resp.PageResp;
import com.fjyedu.${module}.req.${Domain}QueryReq;
import com.fjyedu.${module}.req.${Domain}SaveReq;
import com.fjyedu.${module}.resp.${Domain}QueryResp;

public interface ${Domain}Service {
    /**
     * 新增
     * @param ${domain}SaveReq
     */
    void save(${Domain}SaveReq ${domain}SaveReq);

    /**
     * 分页查询
     * @param req
     * @return
     */
    PageResp<${Domain}QueryResp> queryList(${Domain}QueryReq req);

    /**
     * 删除
     * @param id
     * @return
     */
    void delete(Long id);
}
