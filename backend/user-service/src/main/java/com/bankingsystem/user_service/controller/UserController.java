package com.bankingsystem.user_service.controller;

import com.bankingsystem.user_service.UserServiceApplication;
import com.bankingsystem.user_service.model.User;
import com.bankingsystem.user_service.service.UserService;
import com.bankingsystem.user_service.service.UserServiceImpl;
import org.hibernate.sql.Delete;
import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

//    public UserController(UserService userService){
//        this.userService = userService;
//    }

//    Create User
    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

//    Get User by Id
    @GetMapping("/{userId}")
    public User getUserById(@PathVariable String userId){
        return userService.getUserById(userId);
    }

//    Get all users
    @GetMapping
    public List<User> getUsers(){
        return userService.getAllUsers();
    }

//    Update User
    @PutMapping("/{userId}")
    public User updateUser(@PathVariable String userId, @RequestBody User user){
        return userService.updateUser(userId, user);
    }

//    Delete User
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable String userId){
        userService.deleteUser(userId);
        return "User deleted successfully";
    }
}
