package com.sushant.homeworklibrary.controllers;

import com.sushant.homeworklibrary.dto.CreateUserRequest;
import com.sushant.homeworklibrary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createuser")
    public ResponseEntity<String> createUser(@RequestBody CreateUserRequest createUserRequest) {

        String message = this.userService.createUser(createUserRequest);
        return ResponseEntity.ok(message);

    }
}
