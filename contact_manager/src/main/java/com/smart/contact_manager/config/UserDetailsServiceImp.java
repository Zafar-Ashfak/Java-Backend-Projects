package com.smart.contact_manager.config;

import com.smart.contact_manager.dao.UserRepository;
import com.smart.contact_manager.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user = userRepository.getUserByEmail(username);
       if (user == null) {
           throw new UsernameNotFoundException("User not found");
       }

       CustomUserDetails customUserDetails = new CustomUserDetails(user);
        return customUserDetails;
    }
}
