package com.plotinlife.frontendweb.auth.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.plotinlife.frontendweb.member.adapter.MemberAdapter;
import com.plotinlife.frontendweb.member.adapter.dto.GetMemberByUsernameRequest;
import com.plotinlife.frontendweb.member.domain.Member;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailsService {

    private final MemberAdapter memberAdapter;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        GetMemberByUsernameRequest request = new GetMemberByUsernameRequest(username);
        
        Member member = memberAdapter.getMembersByUsername(request)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + username));

        return User.builder()
                .username(member.getUsername())
                .password(member.getPassword())
                .roles(member.getRole().replace("ROLE_", ""))
                .build();
    }
}
