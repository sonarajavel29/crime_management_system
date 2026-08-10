package com.cms.model;

import com.cms.enums.IncidentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int incidentId;

    @Column(unique = true)
    private String FIRNo;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String incidentType;

    private String location;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    private LocalDateTime reportedDate;

    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "citizen_id",nullable = false)
    private Citizen citizen;

    @ManyToOne
    @JoinColumn(name = "station_head_id")
    private StationHead stationHead;
}
