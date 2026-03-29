package com.ikun.train.member.service;

import cn.hutool.core.collection.CollUtil;
import com.ikun.train.common.exception.BusinessException;
import com.ikun.train.common.exception.BusinessExceptionEnum;
import com.ikun.train.common.util.SnowUtil;
import com.ikun.train.member.domain.Member;
import com.ikun.train.member.domain.MemberExample;
import com.ikun.train.member.mapper.MemberMapper;
import com.ikun.train.member.req.MemberRegisterReq;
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

    public long register(MemberRegisterReq memberRegisterReq){

        String mobile = memberRegisterReq.getMobile();
        MemberExample example = new MemberExample();
        example.createCriteria().andMobileEqualTo(mobile);
        List<Member> members = memberMapper.selectByExample(example);
        if(CollUtil.isNotEmpty(members)){
            throw new BusinessException(BusinessExceptionEnum.MEMBER_MOBILE_EXIST);
        }

        Member member = new Member();
        member.setMobile(mobile);
        member.setId(SnowUtil.getSnowflakeNextId());

        memberMapper.insert(member);
        return member.getId();
    }

}
