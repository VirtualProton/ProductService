package com.scaler.productservice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample")
public class SampleController {
    @GetMapping("/sayHello")
    public String sample(){
        return "Hello World";
    }

    @GetMapping("/sayHello2")
    public String sample2(){
        return "Hello World Again!";
    }
}
