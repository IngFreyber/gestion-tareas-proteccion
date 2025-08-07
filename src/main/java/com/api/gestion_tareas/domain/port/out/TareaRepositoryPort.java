package com.api.gestion_tareas.domain.port.out;

import com.api.gestion_tareas.domain.model.Tarea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TareaRepositoryPort {
    Tarea guardar(Tarea tarea);
    List<Tarea> buscarPorUsuario(Long idUsuario);
    Optional<Tarea> buscarPorId(Long idTarea);
    void eliminar(Long idTarea);
    Page<Tarea> listarTodas(Pageable pageable);
}
