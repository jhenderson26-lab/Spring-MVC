package com.example.demo2.actor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    @Query("SELECT a FROM Actor a WHERE a.email = ?1")
    Optional<Actor> findActorByEmail(String email);

    @Query("SELECT a FROM Actor a WHERE a.id = ?1")
    Optional<Actor> findActorById(Long Id);


}
