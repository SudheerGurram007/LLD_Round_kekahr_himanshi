package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/add")
    public int add(@RequestParam int a,
                   @RequestParam int b) {
        return a + b;
    }

    @GetMapping("/hello/{name}")
    public String greet(@PathVariable String name) {
        return "Hello " + name;
    }

    @PostMapping("/message")
    public String message(@RequestBody String body) {
        return "Received: " + body;
    }
}