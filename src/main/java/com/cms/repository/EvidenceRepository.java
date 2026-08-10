package com.cms.repository;
import com.cms.model.Evidence;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EvidenceRepository extends JpaRepository<Evidence, Long>{

    @Query("""
            select e
            from Evidence e
            where e.evidenceId = ?1 and e.isActive=true 
            """)
    Optional<Evidence> fetchById(long id);

    @Query("""
            select e
            from Evidence e
            where e.isActive=true
            """)
    Page<Evidence> fetchAll(Pageable pageable);

    // --- ADDED: and e.isActive=true ---
    @Query("""
       select e from Evidence e
       where e.incident.incidentId = ?1 and e.isActive = true
       """)
    List<Evidence> getEvidenceByIncident(int incidentId);

    // --- ADDED: and e.isActive=true ---
    @Query("""
       select e from Evidence e
       where e.officer.officerId = ?1 and e.isActive = true
       """)
    List<Evidence> getEvidenceByOfficer(int officerId);

    @Query("""
        select e
        from Evidence e
        where e.incident.stationHead.stationHeadId = ?1
        and e.isActive = true
        """)
    Page<Evidence> getByStationHeadId(
            long stationHeadId,
            Pageable pageable
    );
}