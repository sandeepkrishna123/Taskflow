package com.example.Taskflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskflow.dto.LoginRequest;
import com.example.Taskflow.dto.UserResponse;
import com.example.Taskflow.model.User;
import com.example.Taskflow.security.JwtUtil;
import com.example.Taskflow.service.Userservice;



@RestController
@RequestMapping("api/auth")
public class AuthController {
@Autowired
Userservice userService;
@Autowired
JwtUtil jwt;


@PostMapping("/signup")
public UserResponse signup(@RequestBody User user) {
	return userService.mapUser(user);
	
}
@PostMapping("/login")
public String login(@RequestBody LoginRequest request) {

    UserDetails userDetails =
            userService.login(request.getEmail(), request.getPassword());

    String token = jwt.generatetoken(userDetails.getUsername());

    return token;
}

@PutMapping("/update")
public User updateUser(@RequestBody User user) {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    return userService.updateuser(user, email);
}
@DeleteMapping("/delete")
public User deleteUser() {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    return userService.deleteuser(email);
}

}
