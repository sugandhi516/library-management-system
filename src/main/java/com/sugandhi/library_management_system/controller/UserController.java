package com.sugandhi.library_management_system.controller;

import com.sugandhi.library_management_system.dto.CurrentUserResponse;
import com.sugandhi.library_management_system.entity.User;
import com.sugandhi.library_management_system.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @GetMapping("/me")
    public CurrentUserResponse getCurrentUser(Authentication authentication) {
        User user = userService.getUserByEmail(authentication.getName());
        return new CurrentUserResponse(
                user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}