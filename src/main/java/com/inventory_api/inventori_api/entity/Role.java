package com.inventory_api.inventori_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "description",  length = 255)
    private String description;

    //constructores
    protected Role() {
    }

    public Role(String name, String description) {
        this.name = name;
        this.description = description;
    }

    //getter y setter
    public Long getId() {return id;}

    public String getName() { return name;}
    public void setName(String name) {this.name = name;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

}