package com.sushant.homeworklibrary.service;

import com.sushant.homeworklibrary.dto.CreateUserRequest;
import com.sushant.homeworklibrary.models.Role;
import com.sushant.homeworklibrary.models.User;
import com.sushant.homeworklibrary.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String createUser(CreateUserRequest createUserRequest) {

        User user = new User();
        user.setName(createUserRequest.getName());
        user.setEmail(createUserRequest.getEmail());
        user.setRole(Role.valueOf(createUserRequest.getRole()));
        User savedUser = this.userRepository.save(user);
        return savedUser.getName() + " saved successfully. userId: " + savedUser.getUserId();

    }
}
