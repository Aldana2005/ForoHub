package com.forohub.ForoHub.repository;

import com.forohub.ForoHub.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    List<Topico> findTop10ByOrderByFechaCreacionAsc();
    @Query("SELECT t FROM Topico t WHERE t.curso.nombre = :nombre AND YEAR(t.fechaCreacion) = :anio")
    List<Topico> buscarPorCursoYAnio(@Param("nombre") String nombre, @Param("anio") int anio);
    Page<Topico> findByCursoNombre(String nombre, Pageable pageable);
    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}