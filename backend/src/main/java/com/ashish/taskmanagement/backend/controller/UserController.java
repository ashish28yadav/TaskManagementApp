package com.ashish.taskmanagement.backend.controller;

import com.ashish.taskmanagement.backend.model.UserProfileEntity;
import com.ashish.taskmanagement.backend.repository.UserProfileRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserProfileRepository userProfileRepository;

    public UserController(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<UserProfileEntity> getUserProfile() {
        return userProfileRepository.findById("u1")
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
