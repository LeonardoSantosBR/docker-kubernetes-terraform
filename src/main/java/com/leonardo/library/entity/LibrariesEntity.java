package com.leonardo.library.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "libraries")
public class LibrariesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 150)
    private String type;

    @Column(nullable = false, length = 150)
    private String location;

    @Column(length = 150)
    private String phone;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "deleted_at")
    private OffsetDateTime deletedAt;

    protected LibrariesEntity() {
    }

    public LibrariesEntity(String name, String type, String location, String phone) {
        this.name = name;
        this.type = type;
        this.location = location;
        this.phone = phone;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void update(String name, String type, String location, String phone) {
        this.name = name;
        this.type = type;
        this.location = location;
        this.phone = phone;
        this.updatedAt = OffsetDateTime.now();
    }

    public void delete() {
        deletedAt = OffsetDateTime.now();
        updatedAt = deletedAt;
    }
}
