package com.inventory_api.inventori_api.entity;

import java.time.Instant;
import jakarta.persistence.*;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "description",length = 500)
    private String description;

    @Column( name = "active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    //contructores
    protected Category() {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
        this.active = true;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    //getter y setter
    public Long getId() {return id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Instant getCreatedAt() {return createdAt;}
}