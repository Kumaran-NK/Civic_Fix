package com.example.civic_fix.Entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "issue")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "issue_id")
    private Long issueId;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    // ----------- WHO REPORTED THE ISSUE -----------
    @ManyToOne
    @JoinColumn(name = "reported_by", nullable = false)
    private User reportedBy;

    // ----------- ISSUE CATEGORY -----------
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private IssueCategory category;

    // ----------- SEVERITY / PRIORITY -----------
    @Column(name = "severity_level")
    private String severityLevel;

    @Column(name = "priority_level")
    private String priorityLevel;

    @Column(name = "priority_score")
    private Integer priorityScore;

    // ----------- STATUS -----------
    @Column(nullable = false)
    private String status = "REPORTED";

    // ----------- LOCATION -----------
    private Double latitude;
    private Double longitude;

    @Column(name = "location_type")
    private String locationType;

    // ----------- ASSIGNMENT -----------
    @ManyToOne
    @JoinColumn(name = "assigned_department_id")
    private Department assignedDepartment;

    @ManyToOne
    @JoinColumn(name = "assigned_officer_id")
    private User assignedOfficer;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    // ----------- TIMESTAMPS -----------
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
