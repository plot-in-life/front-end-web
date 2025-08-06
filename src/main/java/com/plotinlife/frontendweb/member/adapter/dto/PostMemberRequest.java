package com.plotinlife.frontendweb.member.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PostMemberRequest {
    private final String username;
    private final String password;
}
