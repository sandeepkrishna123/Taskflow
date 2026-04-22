package com.example.Taskflow.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Taskflow.dto.UserResponse;
import com.example.Taskflow.model.User;
import com.example.Taskflow.repositry.UserRepo;
@Service
public class Userservice {
@Autowired
UserRepo userrepo;
@Autowired
private BCryptPasswordEncoder encoder;
public User signup(User user) {
	String encodedpassword=encoder.encode(user.getPassword());
	user.setPassword(encodedpassword);
	return userrepo.save(user);
}
public UserDetails login(String email, String password) {

    User user = userrepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!encoder.matches(password, user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .roles(user.getRole())
            .build();
}
public UserDetails loadUserByUsername(String email) {
    User user = userrepo.findByEmail(email).orElseThrow();

    return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .roles(user.getRole())
            .build();
}
public User findByEmail(String email) {
	User user = userrepo.findByEmail(email).orElseThrow();
	return user;
}
public List<User> getallusers(){
	return userrepo.findAll();
	}
public User updateuser(User u, String email) {

    User user = userrepo.findByEmail(email).orElseThrow();

    user.setName(u.getName());
    user.setEmail(u.getEmail());

    // 🔥 encode password again
    user.setPassword(encoder.encode(u.getPassword()));

    user.setRole(u.getRole());

    return userrepo.save(user);
}
public User deleteuser(String email) {
	User user=userrepo.findByEmail(email).orElseThrow();
	userrepo.delete(user);
	return user;
}
public UserResponse mapUser(User user) {

    UserResponse res = new UserResponse();

    res.setId(user.getId());
    res.setName(user.getName());
    res.setEmail(user.getEmail());
    res.setRole(user.getRole());

    return res;
}
}
