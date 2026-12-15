package com.inventory_api.inventori_api.entity;

import java.time.Instant;
import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class AppUser {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "email", nullable = false, unique =  true, length = 254)
    private String email; 

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    //constructores
    protected AppUser(){
    }

    public AppUser(String username, String email, String passwordHash) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    //Getter y Setter
    public Long getId() {return id;}

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPassword_hash() {return passwordHash;}
    public void setPassword_hash(String passwordHash) {this.passwordHash = passwordHash;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Instant getCreatedAt() {return createdAt;}
}