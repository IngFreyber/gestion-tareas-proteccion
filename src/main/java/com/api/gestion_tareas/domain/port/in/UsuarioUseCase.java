package com.api.gestion_tareas.domain.port.in;

import com.api.gestion_tareas.application.dto.LoginResponse;
import com.api.gestion_tareas.domain.model.Usuario;

import java.util.List;

public interface UsuarioUseCase {
    Usuario registrarUsuario(Usuario usuario);
    LoginResponse login(String email, String password);
    Usuario obtenerUsuarioPorEmail(String email);
    List<Usuario> listarUsuarios();

}
