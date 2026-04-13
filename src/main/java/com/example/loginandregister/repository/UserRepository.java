package com.example.loginandregister.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.loginandregister.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // select * from user where email = ?
    User findByEmail(String email);
    
}
 