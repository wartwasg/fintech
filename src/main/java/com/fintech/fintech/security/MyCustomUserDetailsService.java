package com.fintech.fintech.security;

import com.fintech.fintech.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyCustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public MyCustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String phone) throws UsernameNotFoundException {
        UserDetails user = userRepository.findUserByPhone(phone);
        if (user == null) throw new UsernameNotFoundException("Invalid username or password");
        return user;
    }
}
