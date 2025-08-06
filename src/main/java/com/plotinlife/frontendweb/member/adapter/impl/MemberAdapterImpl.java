package com.plotinlife.frontendweb.member.adapter.impl;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.plotinlife.frontendweb.member.adapter.MemberAdapter;
import com.plotinlife.frontendweb.member.adapter.dto.GetMemberByIdRequest;
import com.plotinlife.frontendweb.member.adapter.dto.GetMemberByUsernameRequest;
import com.plotinlife.frontendweb.member.adapter.dto.PostMemberRequest;
import com.plotinlife.frontendweb.member.adapter.dto.PostMemberResponse;
import com.plotinlife.frontendweb.member.domain.Member;

@Repository
public class MemberAdapterImpl implements MemberAdapter {

    private final ConcurrentHashMap<String, Member> members = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);
    private final PasswordEncoder passwordEncoder;

    public MemberAdapterImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public PostMemberResponse postMembers(PostMemberRequest postMemberRequest) {
        String newId = String.valueOf(sequence.incrementAndGet());
        Member member = new Member(newId, postMemberRequest.getUsername(), passwordEncoder.encode(postMemberRequest.getPassword()), "ROLE_USER");
        
        members.put(member.getId(), member);
        return new PostMemberResponse(member.getId(), member.getUsername());
    }

    @Override
    public Optional<Member> getMembersById(GetMemberByIdRequest getMemberRequest) {
        return Optional.ofNullable(members.get(getMemberRequest.getMemberId()));
    }

    @Override
    public Optional<Member> getMembersByUsername(GetMemberByUsernameRequest getMemberByUsernameRequest) {
        return members.values().stream()
                .filter(member -> member.getUsername().equals(getMemberByUsernameRequest.getUsername()))
                .findFirst();
    }
}
