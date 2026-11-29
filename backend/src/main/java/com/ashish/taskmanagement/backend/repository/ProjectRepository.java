package com.ashish.taskmanagement.backend.repository;

import com.ashish.taskmanagement.backend.model.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, String> {
}
