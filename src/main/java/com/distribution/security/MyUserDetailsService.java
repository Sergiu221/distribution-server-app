package com.distribution.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyUserDetailsService implements UserDetailsService {
    // Temporary hard-coded user until real users exist (roadmap 2.1 / Phase 4).
    // Stored as a BCrypt hash ("sergiu"): SecurityWebConfig uses
    // BCryptPasswordEncoder.
    private static final String USERNAME = "sergiu";
    private static final String PASSWORD_HASH = "$2a$10$i2Ec.usanrtBCQnLLJNIduH9yJ5du4wFx8sQllHOmwe1wuj8D5GXW";

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (!USERNAME.equals(username)) {
            throw new UsernameNotFoundException("Unknown user: " + username);
        }
        return new User(USERNAME, PASSWORD_HASH, List.of());
    }
}
