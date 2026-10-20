package com.signup.repo;

import com.signup.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public interface UserRepo extends JpaRepository<User,Integer> {
    User findByname(String name);
}
