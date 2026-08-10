package com.cms.repository;

import com.cms.model.Station;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StationRepository extends JpaRepository<Station, Long>  {

    @Query("""
            select s
            from Station s
            where s.stationId = ?1
            """)
    Optional<Station> fetchById(long id);

    @Query("""
            select s
            from Station s
            """)
    Page<Station> fetchAll(Pageable pageable);

}
