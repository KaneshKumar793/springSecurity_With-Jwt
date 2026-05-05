package com.kanesh.Spring_Sec_Demo.service;

import com.kanesh.Spring_Sec_Demo.dao.UserRepo;
import com.kanesh.Spring_Sec_Demo.model.User;
import com.kanesh.Spring_Sec_Demo.model.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {


    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername (String username) throws UsernameNotFoundException {

       User user =  repo.findByUsername(username);

       if ((user == null)){
           System.out.println("User 404");
           throw new UsernameNotFoundException("User 404");
       }

         return new UserPrinciple(user);
     }
}
