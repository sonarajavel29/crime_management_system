package com.cms.repository;

import com.cms.model.OfficerAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface OfficerAssignmentRepository extends JpaRepository<OfficerAssignment,Integer> {

    @Query("""
            select oa
            from OfficerAssignment oa
            where oa.assignmentId = ?1
            """)
    Optional<OfficerAssignment> fetchById(int id);

    @Query("""
            select oa
            from OfficerAssignment oa
            """)
    Page<OfficerAssignment> fetchAll(Pageable pageable);

    @Query("""
        select oa.officer.officerId,
        count(oa)
        from OfficerAssignment oa
        group by oa.officer.officerId
        """)
    Page<Object[]> officerWorkload(Pageable pageable);

    @Query("""
       select oa
       from OfficerAssignment oa
       where oa.incident.incidentId = ?1
       and oa.officer.officerId = ?2
       """)
    Optional<OfficerAssignment> fetchByIncidentAndOfficer(int incidentId, int officerId);

    @Query("""
        select count(oa) > 0
        from OfficerAssignment oa
        where oa.incident.incidentId = ?1
        """)
    boolean existsByIncidentId(int incidentId);

}