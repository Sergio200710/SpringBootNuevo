package com.DAM.DAM1.Repositorio;

import com.DAM.DAM1.Dominio.Director;
import org.springframework.data.jpa.repository.JpaRepository; // IMPORTANTE
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Long> {
    List<Director> findByNacionalidad(String nacionalidad);
}
