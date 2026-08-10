package com.cms.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Citizen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int citizenId;

    private String aadharNum;

    private LocalDate dob;

    private boolean isActive = true;

    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;
}
