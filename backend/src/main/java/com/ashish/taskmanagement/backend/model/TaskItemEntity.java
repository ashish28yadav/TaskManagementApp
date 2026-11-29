package com.ashish.taskmanagement.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "task_items")
public class TaskItemEntity {

    @Id
    private String id;
    private String projectCategory;
    private String title;
    private String time;
    private String status; // DONE, IN_PROGRESS, TO_DO
    private String iconResName;
    private String iconTintHex;
    private String iconBackgroundColorHex;

    public TaskItemEntity() {}

    public TaskItemEntity(String id, String projectCategory, String title, String time, String status,
                          String iconResName, String iconTintHex, String iconBackgroundColorHex) {
        this.id = id;
        this.projectCategory = projectCategory;
        this.title = title;
        this.time = time;
        this.status = status;
        this.iconResName = iconResName;
        this.iconTintHex = iconTintHex;
        this.iconBackgroundColorHex = iconBackgroundColorHex;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProjectCategory() { return projectCategory; }
    public void setProjectCategory(String projectCategory) { this.projectCategory = projectCategory; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getIconResName() { return iconResName; }
    public void setIconResName(String iconResName) { this.iconResName = iconResName; }

    public String getIconTintHex() { return iconTintHex; }
    public void setIconTintHex(String iconTintHex) { this.iconTintHex = iconTintHex; }

    public String getIconBackgroundColorHex() { return iconBackgroundColorHex; }
    public void setIconBackgroundColorHex(String iconBackgroundColorHex) { this.iconBackgroundColorHex = iconBackgroundColorHex; }
}
