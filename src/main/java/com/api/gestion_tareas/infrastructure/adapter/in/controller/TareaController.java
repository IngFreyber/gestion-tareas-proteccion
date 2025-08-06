package com.api.gestion_tareas.infrastructure.adapter.in.controller;

import com.api.gestion_tareas.domain.model.Tarea;
import com.api.gestion_tareas.domain.port.in.TareaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tareas")
@RequiredArgsConstructor
public class TareaController {
    private final TareaUseCase tareaUseCase;

    @PostMapping
    @PreAuthorize("hasAnyRole('adm', 'user')")
    public Tarea crearTarea(@RequestBody Tarea tarea) {
        return tareaUseCase.crearTarea(tarea);
    }

    @GetMapping("/{idUsuario}")
    @PreAuthorize("hasAnyRole('adm', 'user')")
    public List<Tarea> listarTareas(@PathVariable Long idUsuario) {
        return tareaUseCase.listarTareasPorUsuario(idUsuario);
    }

    @PutMapping("/{idTarea}")
    @PreAuthorize("hasAnyRole('adm', 'user')")
    public Tarea actualizarTarea(@PathVariable Long idTarea, @RequestBody Tarea tarea) {
        return tareaUseCase.actualizarTarea(idTarea, tarea);
    }

    @DeleteMapping("/{idTarea}")
    @PreAuthorize("hasAnyRole('adm', 'user')")
    public void eliminarTarea(@PathVariable Long idTarea) {
        tareaUseCase.eliminarTarea(idTarea);
    }
}
