package com.kanesh.Spring_Sec_Demo.controller;

import com.kanesh.Spring_Sec_Demo.model.User;
import com.kanesh.Spring_Sec_Demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

   @Autowired
   private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user){

        return service.register(user);
    }
}
