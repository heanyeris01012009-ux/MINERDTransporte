package com.minerd.transporte.repository;

import com.minerd.transporte.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    List<Estudiante> findByEstado(String estado);

    @Query("SELECT e FROM Estudiante e WHERE " +
           "LOWER(e.nombre) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
           "LOWER(e.cedula) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
           "LOWER(e.centroEducativo) LIKE LOWER(CONCAT('%',:q,'%'))")
    List<Estudiante> buscar(@Param("q") String q);

    long countByEstado(String estado);
}