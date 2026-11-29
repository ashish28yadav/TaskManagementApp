package com.ashish.taskmanagement.backend.config;

import com.ashish.taskmanagement.backend.model.ProjectEntity;
import com.ashish.taskmanagement.backend.model.TaskItemEntity;
import com.ashish.taskmanagement.backend.model.UserProfileEntity;
import com.ashish.taskmanagement.backend.repository.ProjectRepository;
import com.ashish.taskmanagement.backend.repository.TaskItemRepository;
import com.ashish.taskmanagement.backend.repository.UserProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserProfileRepository userProfileRepository;
    private final ProjectRepository projectRepository;
    private final TaskItemRepository taskItemRepository;

    public DataInitializer(UserProfileRepository userProfileRepository,
                           ProjectRepository projectRepository,
                           TaskItemRepository taskItemRepository) {
        this.userProfileRepository = userProfileRepository;
        this.projectRepository = projectRepository;
        this.taskItemRepository = taskItemRepository;
    }

    @Override
    public void run(String... args) {
        // Seed User Profile
        userProfileRepository.save(new UserProfileEntity("u1", "Livia Vaccaro", "Hello!", true));

        // Seed Projects
        projectRepository.save(new ProjectEntity("p1", "Office Project", "Grocery shopping app\ndesign",
                "App design for super shops", "Work", "01 May, 2022", "30 June, 2022",
                0.70f, "#007AFF", "ic_briefcase", "#E8F4FE", "#FFEAEF"));

        projectRepository.save(new ProjectEntity("p2", "Personal Project", "Uber Eats redesign\nchallange",
                "UI UX Redesign challenge", "Personal", "10 May, 2022", "15 July, 2022",
                0.52f, "#FF6B4A", "ic_user_octagon", "#FFF0E6", "#FFE5D9"));

        projectRepository.save(new ProjectEntity("p3", "Daily Study", "Jetpack Compose\nMasterclass",
                "Advanced Android UI development", "Study", "01 Jan, 2022", "31 Dec, 2022",
                0.87f, "#7E57C2", "ic_book", "#F3E8FF", "#E2CCFF"));

        // Seed Tasks
        taskItemRepository.save(new TaskItemEntity("t1", "Grocery shopping app design", "Market Research",
                "10:00 AM", "DONE", "ic_briefcase", "#FF527B", "#FFEAEF"));

        taskItemRepository.save(new TaskItemEntity("t2", "Grocery shopping app design", "Competitive Analysis",
                "12:00 PM", "IN_PROGRESS", "ic_briefcase", "#FF527B", "#FFEAEF"));

        taskItemRepository.save(new TaskItemEntity("t3", "Uber Eats redesign challange", "Create Low-fidelity Wireframe",
                "07:00 PM", "TO_DO", "ic_user_octagon", "#6C38FF", "#EAE5FF"));

        taskItemRepository.save(new TaskItemEntity("t4", "About design sprint", "How to pitch a Design Sprint",
                "09:00 PM", "TO_DO", "ic_book", "#FF8A00", "#FFE8D6"));
    }
}
