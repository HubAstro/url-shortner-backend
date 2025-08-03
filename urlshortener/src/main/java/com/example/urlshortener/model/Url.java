package com.example.urlshortener.model;

import com.fasterxml.jackson.annotation.JsonBackReference; // <-- IMPORT THIS
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(name = "original_url", nullable = false)
    private String originalUrl;

    @Column(name = "short_url", nullable = false, unique = true)
    private String shortUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonBackReference // <-- ADD THIS ANNOTATION
    private User user;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    // ... constructors, getters, setters, and @PrePersist remain the same ...
    @PrePersist
    protected void onCreate() { this.createdAt = LocalDateTime.now(); }
    public Url() {}
    public Url(String title, String originalUrl, String shortUrl, User user) { this.title = title; this.originalUrl = originalUrl; this.shortUrl = shortUrl; this.user = user; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }
    public String getShortUrl() { return shortUrl; }
    public void setShortUrl(String shortUrl) { this.shortUrl = shortUrl; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}