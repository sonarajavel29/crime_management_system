package com.cms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class IncidentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int historyId;

    private String oldStatus;

    private String newStatus;

    private LocalDateTime updatedDate;

    private String remarks;

    @ManyToOne
    @JoinColumn(name = "incident_id",nullable = false)
    private Incident incident;
}
