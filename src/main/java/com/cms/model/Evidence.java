package com.cms.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evidence{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int evidenceId;

    private String fileName;

    private String fileType;

    private LocalDateTime uploadedDate;

    private boolean isActive;

    private String approvalStatus;

    @Column(columnDefinition = "TEXT")
    private String reviewRemarks;

    @Column(name = "file_path")
    private String filePath;

    @ManyToOne
    @JoinColumn(name = "incident_id",nullable = false)
    private Incident incident;

    @ManyToOne
    @JoinColumn(name = "officer_id",nullable = false)
    private Officer officer;
}

