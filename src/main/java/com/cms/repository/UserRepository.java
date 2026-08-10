package com.cms.repository;

import com.cms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    @Query("""
            select u
            from User u
            where u.id = ?1 
            """)
    Optional<User> fetchById(long id);

    @Query("""
            select u
            from User u
            """)
    List<User> fetchAll();

    @Query("""
            select u from User u where u.username = ?1 
            """)
    Optional<User> loadUserByUsername(String username);

    Optional<User> findByUsername(String username);
}
