package com.kanesh.Spring_Sec_Demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContoller {

    @GetMapping("/hello")
    public String greet(HttpServletRequest request){
        return "Hello Secure World!!!!!" + request.getSession().getId();
    }

    @GetMapping("/details")
    public String details(HttpServletRequest request){
        return "this is all about car details now that on u" + request.getSession().getId();
    }
}
