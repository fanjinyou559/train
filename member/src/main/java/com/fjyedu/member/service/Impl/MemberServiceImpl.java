package com.fjyedu.member.service.Impl;

import com.fjyedu.member.mapper.MemberMapper;
import com.fjyedu.member.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberMapper memberMapper;
    @Override
    public int getCount() {
        return Math.toIntExact(memberMapper.countByExample(null));
    }
}
