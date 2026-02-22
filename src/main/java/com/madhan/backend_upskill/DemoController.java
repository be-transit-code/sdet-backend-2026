package com.madhan.backend_upskill;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/hello")
    public String hello() {
        return "{\"message\":\"QA → Backend Day 1 SUCCESS! 🚀\"}";
    }
}
