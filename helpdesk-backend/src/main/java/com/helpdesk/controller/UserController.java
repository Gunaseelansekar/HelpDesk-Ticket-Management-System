
package com.helpdesk.controller;

import com.helpdesk.dto.RegisterRequest;
import com.helpdesk.entity.User;
import com.helpdesk.service.UserService;
import org.springframework.web.bind.annotation.*;
import com.helpdesk.dto.LoginRequest;
import java.util.Optional;
import com.helpdesk.dto.LoginResponse;
import com.helpdesk.dto.UserResponse;
import org.springframework.web.bind.annotation.PathVariable;
@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping("/login")
    public LoginResponse loginUser(
            @RequestBody LoginRequest request) {

        return userService.loginUser(request);
    }

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/email/{email}")
    public UserResponse getUserByEmail(@PathVariable String email) {

        return userService.getUserByEmail(email);
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }
}
