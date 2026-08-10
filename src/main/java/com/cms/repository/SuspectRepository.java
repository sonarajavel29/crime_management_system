package com.cms.repository;

import com.cms.model.Suspect;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuspectRepository extends JpaRepository<Suspect, Long> {

    @Query("""
            select s
            from Suspect s
            where s.suspectId = ?1 and s.isActive = true
            """)
    Optional<Suspect> fetchById(long id);

    @Query("""
            select s
            from Suspect s
            where s.isActive = true
            """)
    Page<Suspect> fetchAll(Pageable pageable);

    @Query("""
            select s
            from Suspect s
            where LOWER(s.name) LIKE LOWER(CONCAT('%', ?1, '%'))
            and s.isActive = true
            """)
    List<Suspect> searchByName(String query);

    @Query("""
            select s
            from Suspect s
            where LOWER(s.alias) LIKE LOWER(CONCAT('%', ?1, '%'))
            and s.isActive = true
            """)
    List<Suspect> searchByAlias(String query);

    @Query("""
            select s
            from Suspect s
            where LOWER(s.identifyingMarks) LIKE LOWER(CONCAT('%', ?1, '%'))
            and s.isActive = true
            """)
    List<Suspect> searchByIdentifyingMarks(String query);
}