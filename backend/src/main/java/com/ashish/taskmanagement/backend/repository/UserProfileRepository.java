package com.ashish.taskmanagement.backend.repository;

import com.ashish.taskmanagement.backend.model.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfileEntity, String> {
}
