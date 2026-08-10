package com.cms.repository;
import com.cms.model.Incident;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IncidentRepository extends JpaRepository<Incident,Long> {

    @Query("""
            select i
            from Incident i
            where i.incidentId = ?1 and i.isActive=true
            """)
    Optional<Incident> fetchById(long id);

    @Query("""
       select i
       from Incident i
       where i.citizen.citizenId = ?1
       and i.isActive = true
       """)
    Page<Incident> getByCitizenId(
            long citizenId,
            Pageable pageable);


    @Query("""
            select i
            from Incident i
            where i.isActive = true
            """)
    Page<Incident> fetchAll(Pageable pageable);

    @Query("""
        select i
        from Incident i
        where i.status = ?1
        and i.isActive = true
        """)
    Page<Incident> getByStatus(String status, Pageable pageable);

    @Query("""
        select i.status, count(i)
        from Incident i
        where i.isActive = true
        group by i.status
        """)
    Page<Object[]> countIncidentsByStatus(Pageable pageable);

    @Query("""
        select i.incidentType,
               count(i)
        from Incident i
        where i.isActive = true
        group by i.incidentType
        """)
    Page<Object[]> countIncidentsByType(Pageable pageable);

    @Query("""
        select i
        from Incident i
        where i.stationHead.stationHeadId = ?1
        and i.isActive = true
        order by i.reportedDate desc
        """)
    Page<Incident> getByStationHeadId(
            long stationHeadId,
            Pageable pageable
    );

    @Query("""
       select distinct oa.incident
       from OfficerAssignment oa
       where oa.officer.officerId = ?1
       and oa.incident.isActive = true
       """)
    Page<Incident> getIncidentsByOfficer(
            int officerId,
            Pageable pageable);


}
