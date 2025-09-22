package com.securityexample.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notices")
public class NoticeControl {
    @GetMapping("/my-notice")
    public String myNotice() {
        return "my-notice";
    }
}
