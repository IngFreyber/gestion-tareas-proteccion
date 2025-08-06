package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import com.api.gestion_tareas.domain.EstadoTareaEnum;
import com.api.gestion_tareas.domain.model.Tarea;

public interface TareaMapper {
    public static Tarea toDomain(TareaEntity entity) {
        return new Tarea(
                entity.getId(),
                entity.getTitulo(),
                entity.getDescripcion(),
                entity.getFechaVencimiento(),
                EstadoTareaEnum.valueOf(entity.getEstado().name()),
                entity.getUsuarioCreador().getId(),
                entity.getUsuarioAsignado() != null ? entity.getUsuarioAsignado().getId() : null
        );
    }

    public static TareaEntity toEntity(Tarea tarea) {
        TareaEntity entity = new TareaEntity();
        entity.setId(tarea.getId());
        entity.setTitulo(tarea.getTitulo());
        entity.setDescripcion(tarea.getDescripcion());
        entity.setFechaVencimiento(tarea.getFechaVencimiento());
        entity.setEstado(EstadoTareaEnum.valueOf(tarea.getEstado().name()));
        return entity;
    }
}
