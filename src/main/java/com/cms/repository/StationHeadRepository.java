package com.cms.repository;
import com.cms.model.StationHead;
import jdk.jfr.Registered;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StationHeadRepository extends JpaRepository<StationHead, Long>{

    @Query("""
            select sh
            from StationHead sh
            where sh.stationHeadId = ?1 and sh.isActive=true 
      
            """)
    Optional<StationHead> fetchById(long id);

    @Query("""
            select sh
            from StationHead sh
            where sh.isActive=true 
            """)
    Page<StationHead> fetchAll(Pageable pageable);

    @Query("""
        select sh
        from StationHead sh
        where sh.station.stationId = ?1
        and sh.isActive = true
        """)
    Optional<StationHead> findActiveByStationId(long stationId);

    Optional<StationHead> findByUserUsername(String username);

}
