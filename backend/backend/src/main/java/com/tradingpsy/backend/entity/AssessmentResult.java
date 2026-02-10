package com.tradingpsy.backend.entity;

import com.tradingpsy.backend.model.ColorType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "assessment_results")
public class AssessmentResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "primary_type", nullable = false)
    private ColorType primaryType;

    @Enumerated(EnumType.STRING)
    @Column(name = "secondary_type")
    private ColorType secondaryType;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public AssessmentResult() {
    }

    public AssessmentResult(User user, ColorType primaryType, ColorType secondaryType, LocalDateTime timestamp) {
        this.user = user;
        this.primaryType = primaryType;
        this.secondaryType = secondaryType;
        this.timestamp = timestamp;
    }

    @PrePersist
    protected void onCreate() {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ColorType getPrimaryType() {
        return primaryType;
    }

    public void setPrimaryType(ColorType primaryType) {
        this.primaryType = primaryType;
    }

    public ColorType getSecondaryType() {
        return secondaryType;
    }

    public void setSecondaryType(ColorType secondaryType) {
        this.secondaryType = secondaryType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
