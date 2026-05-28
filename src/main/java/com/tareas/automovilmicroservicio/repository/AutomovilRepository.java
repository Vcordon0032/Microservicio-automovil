package com.tareas.automovilmicroservicio.repository;

import com.tareas.automovilmicroservicio.model.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutomovilRepository extends JpaRepository<Automovil, Long> {
}