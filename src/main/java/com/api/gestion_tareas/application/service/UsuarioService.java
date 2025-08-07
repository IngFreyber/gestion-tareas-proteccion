package com.api.gestion_tareas.application.service;

import com.api.gestion_tareas.application.dto.LoginResponse;
import com.api.gestion_tareas.domain.model.Usuario;
import com.api.gestion_tareas.domain.port.in.UsuarioUseCase;
import com.api.gestion_tareas.domain.port.out.UsuarioRepositoryPort;
import com.api.gestion_tareas.infrastructure.security.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UsuarioService implements UsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepositoryPort.guardar(usuario);
    }

    @Override
    public LoginResponse login(String email, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepositoryPort.buscarPorEmail(email);
        if (usuarioOpt.isPresent() && passwordEncoder.matches(password, usuarioOpt.get().getPassword())) {
            Usuario usuario = usuarioOpt.get();

            Set<String> rolesConPrefijo = usuario.getRoles().stream()
                    .map(rol -> rol.startsWith("ROLE_") ? rol : "ROLE_" + rol.toUpperCase())
                    .collect(Collectors.toSet());

            String token = jwtUtil.generarToken(usuario.getEmail(), rolesConPrefijo);

            return new LoginResponse(
                    token,
                    usuario.getNombre(),
                    rolesConPrefijo
            );
        }
        throw new RuntimeException("Credenciales inválidas");
    }

    @Override
    public Usuario obtenerUsuarioPorEmail(String email) {
        return usuarioRepositoryPort.buscarPorEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepositoryPort.listarTodos();
    }
}
