package com.cms.repository;

import com.cms.model.Officer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface OfficerRepository extends JpaRepository<Officer, Long> {

    @Query("""
            select o
            from Officer o
            where o.officerId = ?1 AND o.isActive = true
            """)
    Optional<Officer> fetchById(long id);

    @Query("""
            select o
            from Officer o
            where o.isActive = true
            """)
    Page<Officer> fetchAll(Pageable pageable);

    @Query("""
       select o
       from Officer o
       where o.station.stationHead.stationHeadId = ?1
       and o.isActive = true
       """)
    List<Officer> getOfficersByStationHead(int stationHeadId);

    Optional<Officer> findByUserUsername(String username);


}
