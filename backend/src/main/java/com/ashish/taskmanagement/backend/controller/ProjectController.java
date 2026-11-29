package com.ashish.taskmanagement.backend.controller;

import com.ashish.taskmanagement.backend.model.ProjectEntity;
import com.ashish.taskmanagement.backend.repository.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @GetMapping
    public List<ProjectEntity> getAllProjects() {
        return projectRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<ProjectEntity> createProject(@RequestBody ProjectEntity project) {
        if (project.getId() == null || project.getId().isEmpty()) {
            project.setId(UUID.randomUUID().toString());
        }
        if (project.getIconResName() == null || project.getIconResName().isEmpty()) {
            project.setIconResName("ic_briefcase");
        }
        if (project.getBackgroundColorHex() == null || project.getBackgroundColorHex().isEmpty()) {
            project.setBackgroundColorHex("#E8F4FE");
        }
        if (project.getIconBackgroundColorHex() == null || project.getIconBackgroundColorHex().isEmpty()) {
            project.setIconBackgroundColorHex("#FFEAEF");
        }
        if (project.getProgressColorHex() == null || project.getProgressColorHex().isEmpty()) {
            project.setProgressColorHex("#007AFF");
        }

        ProjectEntity saved = projectRepository.save(project);
        return ResponseEntity.ok(saved);
    }
}
