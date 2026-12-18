package com.inventory_api.inventori_api.entity;

import java.time.Instant;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "audit_log")
public class AuditLog {

    public enum AuditAction {
        CREATE, UPDATE, DELETE, LOGIN, LOGOUT
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "action", nullable = false, length = 30)
    private AuditAction action;

    @NotBlank
    @Column(name = "entity_name", nullable = false, length = 100)
    private String entityName;

    @NotBlank
    @Column(name = "entity_id", nullable = false, length = 100)
    private String entityId;

    @Column(name = "details", columnDefinition = "TEXT")
    private String details;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

//constructores
    protected AuditLog(){
    }

    public AuditLog(AuditAction action, String entityName, String entityId, String details, AppUser user) {
        this.action = action;
        this.entityName = entityName;
        this.entityId = entityId;
        this.details = details;
        this.user = user;
    }

    @PrePersist
    protected void onCreate() {//inicializa las fechas
        this.createdAt = Instant.now();
    }

    //getter y setter
    public Long getId() {return id;}
    public AuditAction getAction() {return action;}
    public String getEntityName() {return entityName;}
    public String getEntityId() {return entityId;}
    public String getDetails() {return details;}
    public Instant getCreatedAt() {return createdAt;}
    public AppUser getUser() {return user;}
}