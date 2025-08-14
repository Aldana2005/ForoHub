package com.forohub.ForoHub.repository;

import com.forohub.ForoHub.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}