package com.example.civic_fix.Entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "issue_update")
public class IssueUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "update_id")
    private Long updateId;
//Beongs to Endha issue
    @ManyToOne
    @JoinColumn(name = "issue_id", nullable = false)
    private Issue issue;

    // (Who )(((((((((made))))))))) the update(((((((((((((((((((((((((((((((( (officer/admin)))))))))))))))))))))))))))))))))
    @ManyToOne
    @JoinColumn(name = "updated_by", nullable = false)
    private User updatedBy;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Column(name = "status_after_update")
    private String statusAfterUpdate;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
