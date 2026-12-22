package com.inventory_api.inventori_api.entity;

import java.time.Instant;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "supplier")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 12)
    @Column(name = "rut", nullable = false, unique = true, length = 12)
    private String rut;

    @NotBlank
    @Size(max = 150)
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Email
    @Size(max = 254)
    @Column(name = "email", length = 254)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Size(max = 255)
    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    //constructores
    protected Supplier() {
    }

    public Supplier(String rut, String name, String email, String phone, String address) {
        this.rut = rut;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    //getter y setter
    public Long getId() {return id;}

    public String getRut() {return rut;}
    public void setRut(String rut) {this.rut = rut;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public String getAddress() {return address;}
    public void setAddress(String address) {this.address = address;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Instant getCreatedAt() {return createdAt;}
}