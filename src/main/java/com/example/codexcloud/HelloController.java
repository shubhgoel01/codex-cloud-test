package com.example.codexcloud;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping(path = "/api/hello", produces = MediaType.APPLICATION_JSON_VALUE)
    public HelloResponse hello() {
        return new HelloResponse("Hello from Codex Cloud");
    }

    public record HelloResponse(String message) {}
}
