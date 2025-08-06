package com.api.gestion_tareas.domain.model;

import com.api.gestion_tareas.domain.EstadoTareaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarea {
    private Long id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaVencimiento;
    private EstadoTareaEnum estado;
    private Long idUsuarioCreador;
    private Long idUsuarioAsignado;
}
