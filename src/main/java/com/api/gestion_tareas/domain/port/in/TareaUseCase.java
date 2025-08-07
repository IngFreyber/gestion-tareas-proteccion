package com.api.gestion_tareas.domain.port.in;

import com.api.gestion_tareas.domain.model.Tarea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TareaUseCase {
    Tarea crearTarea(Tarea tarea);
    List<Tarea> listarTareasPorUsuario(Long idUsuario);
    Tarea actualizarTarea(Long idTarea, Tarea tarea);
    void eliminarTarea(Long idTarea);
    Page<Tarea> listarTareasPaginadas(Pageable pageable);



}
