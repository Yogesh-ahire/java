

// The Custom UserDetailsService (Fulfilling Step 5):
// You must write a class that tells Spring how to talk to your specific database.

package com.securityProject.service;

import com.securityProject.model.UserEntity;
import com.securityProject.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Fetch YOUR database entity
        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // 2. Map it to Spring Security's UserDetails interface
        return User.builder()
                .username(userEntity.getUsername())
                .password(userEntity.getPassword()) // MUST be a BCrypt hash
                .roles(userEntity.getRole()) // e.g., "USER", "ADMIN"
                .build();
    }
}




