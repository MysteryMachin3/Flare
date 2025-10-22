package com.flare.flare.model;

import jakarta.persistence.*; // (Spring Boot 3 uses Jakarta namespaces internally)

@Entity
public class App {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // Constructors
    public App() {}
    public App(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters + Setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}