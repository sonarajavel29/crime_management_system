package com.cms.repository;

import com.cms.model.IncidentHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface IncidentHistoryRepository extends JpaRepository<IncidentHistory, Integer>{

    @Query("""
            select ih
            from IncidentHistory ih
            where ih.historyId = ?1
            """)
    Optional<IncidentHistory> fetchById(int id);

    @Query("""
            select ih
            from IncidentHistory ih
            """)
    Page<IncidentHistory> fetchAll(Pageable pageable);

    @Query("""
       select ih from IncidentHistory ih
       where ih.incident.incidentId = ?1
       order by ih.updatedDate desc
       """)
    List<IncidentHistory> getHistoryByIncident(int incidentId);
}
