package com.api.gestion_tareas.application.service;

import com.api.gestion_tareas.domain.EstadoTareaEnum;
import com.api.gestion_tareas.domain.model.Tarea;
import com.api.gestion_tareas.domain.port.in.TareaUseCase;
import com.api.gestion_tareas.domain.port.out.TareaRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TareaService implements TareaUseCase {

    private final TareaRepositoryPort tareaRepositoryPort;

    @Override
    public Tarea crearTarea(Tarea tarea) {
        tarea.setEstado(EstadoTareaEnum.POR_HACER);
        return tareaRepositoryPort.guardar(tarea);
    }

    @Override
    public List<Tarea> listarTareasPorUsuario(Long idUsuario) {
        return tareaRepositoryPort.buscarPorUsuario(idUsuario);
    }

    @Override
    public Tarea actualizarTarea(Long idTarea, Tarea tarea) {
        Optional<Tarea> tareaExistente = tareaRepositoryPort.buscarPorId(idTarea);
        if (tareaExistente.isPresent()) {
            Tarea t = tareaExistente.get();
            t.setTitulo(tarea.getTitulo());
            t.setDescripcion(tarea.getDescripcion());
            t.setFechaVencimiento(tarea.getFechaVencimiento());
            t.setEstado(tarea.getEstado());
            t.setIdUsuarioAsignado(tarea.getIdUsuarioAsignado());
            return tareaRepositoryPort.guardar(t);
        }
        throw new RuntimeException("Tarea no encontrada");
    }

    @Override
    public void eliminarTarea(Long idTarea) {
        tareaRepositoryPort.eliminar(idTarea);
    }

    @Override
    public Page<Tarea> listarTareasPaginadas(Pageable pageable) {
        return tareaRepositoryPort.listarTodas(pageable);
    }

}
