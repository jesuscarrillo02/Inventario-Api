package com.inventory_api.inventori_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_role")
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    protected UserRole() {
    }

    public UserRole(AppUser user, Role role) {
        this.id = new UserRoleId(null, null);
        this.user = user;
        this.role = role;
    }

    public UserRoleId getId() {return id;}

    public AppUser getUser() {return user;}

    public Role getRole() {return role;}
}