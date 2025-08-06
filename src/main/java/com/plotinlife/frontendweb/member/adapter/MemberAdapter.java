package com.plotinlife.frontendweb.member.adapter;

import java.util.Optional;

import com.plotinlife.frontendweb.member.adapter.dto.GetMemberByIdRequest;
import com.plotinlife.frontendweb.member.adapter.dto.GetMemberByUsernameRequest;
import com.plotinlife.frontendweb.member.adapter.dto.PostMemberRequest;
import com.plotinlife.frontendweb.member.adapter.dto.PostMemberResponse;
import com.plotinlife.frontendweb.member.domain.Member;


public interface MemberAdapter {
    PostMemberResponse postMembers(PostMemberRequest postMemberRequest);
    Optional<Member> getMembersById(GetMemberByIdRequest getMemberRequest);
    Optional<Member> getMembersByUsername(GetMemberByUsernameRequest getMemberByUsernameRequest);
}
