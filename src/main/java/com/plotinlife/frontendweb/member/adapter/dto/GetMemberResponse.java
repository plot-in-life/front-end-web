package com.plotinlife.frontendweb.member.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetMemberResponse {
    private final String id;
    private final String name;
    private final String password;

}