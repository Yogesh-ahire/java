package com.basicAuth.controller;

import com.basicAuth.model.RegisterUserRequest;
import com.basicAuth.model.Role;
import com.basicAuth.model.UserResponse;
import com.basicAuth.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

        private final UserService userService;

        public UserController(UserService userService) {
            this.userService = userService;
        }

        @PostMapping("/user/register")
        public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest) {
            registerUserRequest.setRole(Role.USER);
            UserResponse userResponse = userService.registerUser(registerUserRequest);
            return ResponseEntity.ok(userResponse);
        }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/add")
        public ResponseEntity<UserResponse> registerByAdmin(@RequestBody RegisterUserRequest registerUserRequest) {
            UserResponse userResponse = userService.registerUser(registerUserRequest);
            return ResponseEntity.ok(userResponse);
        }
}
