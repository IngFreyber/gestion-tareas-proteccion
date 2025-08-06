package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaJpaRepository extends JpaRepository<TareaEntity, Long> {
    List<TareaEntity> findByUsuarioCreadorOrUsuarioAsignado(UsuarioEntity creador, UsuarioEntity asignado);
}
