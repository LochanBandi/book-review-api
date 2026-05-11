package com.example.bookreview.service;

import com.example.bookreview.Config.JwtUtil;
import com.example.bookreview.entity.User;
import com.example.bookreview.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public void registerUser (User user) {
        if(userRepository.findUserByEmail(user.getEmail()) == null) {
            String hashPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(hashPassword);
            userRepository.save(user);
        }
        else{
            System.out.println("User already have an account, please login");
        }

    }

    public String loginUser(User user) {
       User existingUser = userRepository.findUserByEmail(user.getEmail());
       if( existingUser != null && passwordEncoder.matches(user.getPassword(),existingUser.getPassword())) {
        return jwtUtil.generateToken(user.getEmail());
       }
       else{
           return "Invalid credentials";
       }
    }

}
