package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userrId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ===== Getters and Setters =====

    public Integer getUserId() {
        return userrId;
    }

    public void setUserId(Integer userrId) {
        this.userrId = userrId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

	public User(Integer userrId, String name, String email, LocalDateTime createdAt) {
		super();
		this.userrId = userrId;
		this.name = name;
		this.email = email;
		this.createdAt = createdAt;
	}

	public User() {
		super();
	}
    
}
