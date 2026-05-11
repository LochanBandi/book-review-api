package com.example.bookreview.Controller;

import com.example.bookreview.entity.User;
import com.example.bookreview.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public void register(@RequestBody User user) {
        userService.registerUser(user);

    }

    @PostMapping("/login")
   public String userLogin(@RequestBody User user) {
        return userService.loginUser(user);
    }

}
