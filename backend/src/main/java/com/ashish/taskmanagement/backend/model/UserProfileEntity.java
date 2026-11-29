package com.ashish.taskmanagement.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_profiles")
public class UserProfileEntity {

    @Id
    private String id;
    private String name;
    private String greeting;
    private boolean hasNotifications;

    public UserProfileEntity() {}

    public UserProfileEntity(String id, String name, String greeting, boolean hasNotifications) {
        this.id = id;
        this.name = name;
        this.greeting = greeting;
        this.hasNotifications = hasNotifications;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGreeting() { return greeting; }
    public void setGreeting(String greeting) { this.greeting = greeting; }

    public boolean isHasNotifications() { return hasNotifications; }
    public void setHasNotifications(boolean hasNotifications) { this.hasNotifications = hasNotifications; }
}
