package com.ikun.train.member.service;

import cn.hutool.core.collection.CollUtil;
import com.ikun.train.member.domain.Member;
import com.ikun.train.member.domain.MemberExample;
import com.ikun.train.member.mapper.MemberMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Resource
    private MemberMapper memberMapper;

    public Integer count(){
        return Math.toIntExact(memberMapper.countByExample(null));
    }

    public long register(String mobile){

        MemberExample example = new MemberExample();
        example.createCriteria().andMobileEqualTo(mobile);
        List<Member> members = memberMapper.selectByExample(example);
        if(CollUtil.isNotEmpty(members)){
            throw new RuntimeException("手机号已注册");
        }

        Member member = new Member();
        member.setMobile(mobile);
        member.setId(System.currentTimeMillis());

        memberMapper.insert(member);
        return member.getId();
    }

}
