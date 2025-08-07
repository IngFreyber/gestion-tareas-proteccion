package com.api.gestion_tareas.application.dto;

import com.api.gestion_tareas.domain.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioResponse {
    private String mensaje;
    private Usuario usuario;
}
