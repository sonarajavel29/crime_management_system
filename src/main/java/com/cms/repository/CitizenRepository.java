package com.cms.repository;
import com.cms.model.Citizen;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CitizenRepository extends JpaRepository <Citizen, Long> {
    @Query("""
            select c
            from Citizen c
            where c.citizenId = ?1 and c.isActive=true
            """)
    Optional<Citizen> fetchById(long id);

    @Query("""
            select c
            from Citizen c
            where c.isActive = true
            """)
    Page<Citizen> fetchAll(Pageable pageable);

    Optional<Citizen> findByUserUsername(String username);
}
