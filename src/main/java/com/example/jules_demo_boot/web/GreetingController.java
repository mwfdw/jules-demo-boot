package com.example.jules_demo_boot.web;

import com.example.jules_demo_boot.dto.GreetingResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class GreetingController {

    @GetMapping("/hello")
    public GreetingResponse hello(@RequestParam(defaultValue = "World") String name) {
        String message = "Hello, " + name + "!";
        String timestamp = LocalDateTime.now().toString();
        return new GreetingResponse(message, timestamp);
    }
}
