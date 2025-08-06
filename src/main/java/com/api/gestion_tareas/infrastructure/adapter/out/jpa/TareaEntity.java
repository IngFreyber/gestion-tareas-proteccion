package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import com.api.gestion_tareas.domain.EstadoTareaEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "tareas")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class TareaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private LocalDate fechaVencimiento;

    @Enumerated(EnumType.STRING)
    private EstadoTareaEnum estado;

    @ManyToOne
    @JoinColumn(name = "usuario_creador_id", nullable = false)
    private UsuarioEntity usuarioCreador;

    @ManyToOne
    @JoinColumn(name = "usuario_asignado_id")
    private UsuarioEntity usuarioAsignado;
}
