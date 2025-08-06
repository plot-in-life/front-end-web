package com.plotinlife.frontendweb.member.service;

import org.springframework.stereotype.Service;

import com.plotinlife.frontendweb.member.adapter.MemberAdapter;
import com.plotinlife.frontendweb.member.adapter.dto.PostMemberRequest;
import com.plotinlife.frontendweb.member.service.dto.CreateMemberRequest;
import com.plotinlife.frontendweb.member.util.MemberDtoConverter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberAdapter memberAdapter;

    public void createMember(CreateMemberRequest request) {
        PostMemberRequest postMemberRequest = MemberDtoConverter.toPostMemberRequest(request);
        memberAdapter.postMembers(postMemberRequest);
    }
}
