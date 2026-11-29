package com.ashish.taskmanagement.backend.repository;

import com.ashish.taskmanagement.backend.model.TaskItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskItemRepository extends JpaRepository<TaskItemEntity, String> {
}
