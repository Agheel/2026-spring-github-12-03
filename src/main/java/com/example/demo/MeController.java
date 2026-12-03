package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    @GetMapping("/api/me")
    public MeResponse getMe() {
        return new MeResponse("여준황");
    }

    public record MeResponse(String name) {
    }
}
