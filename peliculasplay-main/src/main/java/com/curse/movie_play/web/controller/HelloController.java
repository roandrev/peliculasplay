package com.curse.movie_play.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curse.movie_play.domain.service.MoviePlayAiService;

@RestController
public class HelloController {

    private final MoviePlayAiService aiService;

    public HelloController(MoviePlayAiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/")
    public String Hello() {
        return this.aiService.generateGreeting();
    }

}
