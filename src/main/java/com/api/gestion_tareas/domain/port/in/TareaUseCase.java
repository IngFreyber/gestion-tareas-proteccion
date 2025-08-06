package com.api.gestion_tareas.domain.port.in;

import com.api.gestion_tareas.domain.model.Tarea;

import java.util.List;

public interface TareaUseCase {
    Tarea crearTarea(Tarea tarea);
    List<Tarea> listarTareasPorUsuario(Long idUsuario);
    Tarea actualizarTarea(Long idTarea, Tarea tarea);
    void eliminarTarea(Long idTarea);
}
