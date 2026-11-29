package com.ashish.taskmanagement.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class ProjectEntity {

    @Id
    private String id;
    private String category;
    private String title;
    private String description;
    private String taskGroup;
    private String startDate;
    private String endDate;
    private float progress;
    private String progressColorHex;
    private String iconResName;
    private String backgroundColorHex;
    private String iconBackgroundColorHex;

    public ProjectEntity() {}

    public ProjectEntity(String id, String category, String title, String description, String taskGroup,
                         String startDate, String endDate, float progress, String progressColorHex,
                         String iconResName, String backgroundColorHex, String iconBackgroundColorHex) {
        this.id = id;
        this.category = category;
        this.title = title;
        this.description = description;
        this.taskGroup = taskGroup;
        this.startDate = startDate;
        this.endDate = endDate;
        this.progress = progress;
        this.progressColorHex = progressColorHex;
        this.iconResName = iconResName;
        this.backgroundColorHex = backgroundColorHex;
        this.iconBackgroundColorHex = iconBackgroundColorHex;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTaskGroup() { return taskGroup; }
    public void setTaskGroup(String taskGroup) { this.taskGroup = taskGroup; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public float getProgress() { return progress; }
    public void setProgress(float progress) { this.progress = progress; }

    public String getProgressColorHex() { return progressColorHex; }
    public void setProgressColorHex(String progressColorHex) { this.progressColorHex = progressColorHex; }

    public String getIconResName() { return iconResName; }
    public void setIconResName(String iconResName) { this.iconResName = iconResName; }

    public String getBackgroundColorHex() { return backgroundColorHex; }
    public void setBackgroundColorHex(String backgroundColorHex) { this.backgroundColorHex = backgroundColorHex; }

    public String getIconBackgroundColorHex() { return iconBackgroundColorHex; }
    public void setIconBackgroundColorHex(String iconBackgroundColorHex) { this.iconBackgroundColorHex = iconBackgroundColorHex; }
}
