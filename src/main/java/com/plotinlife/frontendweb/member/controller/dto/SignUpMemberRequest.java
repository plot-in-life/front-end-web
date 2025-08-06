package com.plotinlife.frontendweb.member.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignUpMemberRequest {
    private String username;
    private String password;
}
