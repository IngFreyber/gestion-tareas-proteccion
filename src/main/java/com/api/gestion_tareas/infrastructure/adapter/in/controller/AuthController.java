package com.api.gestion_tareas.infrastructure.adapter.in.controller;

import com.api.gestion_tareas.application.dto.LoginResponse;
import com.api.gestion_tareas.application.dto.UsuarioResponse;
import com.api.gestion_tareas.domain.model.Usuario;
import com.api.gestion_tareas.domain.port.in.UsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UsuarioUseCase usuarioUseCase;

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody Usuario usuario) {
        Usuario usuarioCreado = usuarioUseCase.registrarUsuario(usuario);
        UsuarioResponse response = new UsuarioResponse(
                "Usuario registrado exitosamente",
                usuarioCreado
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestParam String email, @RequestParam String password) {
        return usuarioUseCase.login(email, password);
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        return ResponseEntity.ok(usuarioUseCase.listarUsuarios());
    }

}
