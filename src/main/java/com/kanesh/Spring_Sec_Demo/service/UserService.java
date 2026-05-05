package com.kanesh.Spring_Sec_Demo.service;

import com.kanesh.Spring_Sec_Demo.dao.UserRepo;
import com.kanesh.Spring_Sec_Demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public User register(User user) {

        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }



}
