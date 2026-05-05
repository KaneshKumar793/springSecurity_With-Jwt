package com.kanesh.Spring_Sec_Demo.dao;

import com.kanesh.Spring_Sec_Demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {

    User findByUsername(String username);
}
