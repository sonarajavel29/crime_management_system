package com.cms.model;

import com.cms.enums.AssignmentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OfficerAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int assignmentId;

    private LocalDateTime assignedDate;

    private String remarks;

    @Enumerated(EnumType.STRING)
    private AssignmentStatus assignmentStatus;

    @ManyToOne
    @JoinColumn(name = "incident_id",nullable = false)
    private Incident incident;

    @ManyToOne
    @JoinColumn(name = "officer_id",nullable = false)
    private Officer officer;

    @ManyToOne
    @JoinColumn(name = "station_head_id",nullable = false)
    private StationHead stationHead;
}
