package com.plotinlife.frontendweb.member.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetMemberByUsernameRequest {
    private final String username;
}
