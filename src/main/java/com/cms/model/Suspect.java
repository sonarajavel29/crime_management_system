package com.cms.model;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Suspect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long suspectId;

    private String name;
    private String alias;
    private String identifyingMarks;
    private String pastCrimes;
    private String lastKnownLocation;
    private String status;

    private boolean isActive = true;

}
