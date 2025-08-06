package com.plotinlife.frontendweb.member.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetMemberByIdRequest {
    private final String memberId;
}