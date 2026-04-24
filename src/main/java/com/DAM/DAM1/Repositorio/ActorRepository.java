package com.DAM.DAM1.Repositorio;

import com.DAM.DAM1.Dominio.Actor;
import org.springframework.data.jpa.repository.JpaRepository; // IMPORTANTE
import org.springframework.stereotype.Repository;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
    // No escribas nada aquí dentro.
    // Al heredar de JpaRepository, Spring ya sabe hacer el CRUD solo.
}