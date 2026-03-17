package com.bankingsystem.user_service.service;

import com.bankingsystem.user_service.model.User;
import com.bankingsystem.user_service.repository.UserRepository;
import jakarta.persistence.PrePersist;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    public UserServiceImpl (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user){
        return userRepository.save(user);
    }

    @Override
    public User getUserById(String userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }

    @Override
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }


    private long phone;
    private String password;
    private String address;
    private LocalDateTime createdAt;

    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }


    @Override
    public User updateUser(String userId, User user){
        User oldUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setPhone(user.getPhone());
        oldUser.setPassword(user.getPassword());
        oldUser.setAddress(user.getAddress());

        return userRepository.save(oldUser);
    }

    public void deleteUser(String userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        userRepository.delete(user);
    }

}
