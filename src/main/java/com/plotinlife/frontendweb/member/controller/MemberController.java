package com.plotinlife.frontendweb.member.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.plotinlife.frontendweb.member.controller.dto.SignUpMemberRequest;
import com.plotinlife.frontendweb.member.service.MemberService;
import com.plotinlife.frontendweb.member.util.MemberDtoConverter;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute SignUpMemberRequest request) {
        memberService.createMember(MemberDtoConverter.toCreateMemberRequest(request));
        return "redirect:/login";
    }

}
