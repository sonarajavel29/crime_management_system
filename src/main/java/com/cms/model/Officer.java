package com.cms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Officer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int officerId;

    private String badgeNo;

    private String department;

    private String officerRank;

    private LocalDate joinDate;

    private boolean isActive;

    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "station_id",nullable = false)
    private Station station;
}
