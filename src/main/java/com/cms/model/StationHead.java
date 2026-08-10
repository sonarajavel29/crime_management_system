package com.cms.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StationHead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stationHeadId;

    private String stPhone;

    private LocalDate joinDate;

    private boolean isActive;

    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @OneToOne
    @JoinColumn(name = "station_id",nullable = false)
    private Station station;


}
