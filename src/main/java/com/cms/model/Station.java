package com.cms.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stationId;

    private String stationTitle;

    private String stationAddress;

    @OneToOne(mappedBy = "station")
    private StationHead stationHead;
}
