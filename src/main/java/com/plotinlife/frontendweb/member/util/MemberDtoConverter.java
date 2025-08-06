package com.plotinlife.frontendweb.member.util;

import com.plotinlife.frontendweb.member.adapter.dto.PostMemberRequest;
import com.plotinlife.frontendweb.member.controller.dto.SignUpMemberRequest;
import com.plotinlife.frontendweb.member.service.dto.CreateMemberRequest;

public final class MemberDtoConverter {

    private MemberDtoConverter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static PostMemberRequest toPostMemberRequest(CreateMemberRequest createRequest) {
        if (createRequest == null) {
            return null;
        }
        return new PostMemberRequest(
                createRequest.getUsername(),
                createRequest.getPassword());
    }

    public static CreateMemberRequest toCreateMemberRequest(SignUpMemberRequest signUpMemberRequest) {
        if (signUpMemberRequest == null) {
            return null;
        }
        return new CreateMemberRequest(
                signUpMemberRequest.getUsername(),
                signUpMemberRequest.getPassword());
    }
}
