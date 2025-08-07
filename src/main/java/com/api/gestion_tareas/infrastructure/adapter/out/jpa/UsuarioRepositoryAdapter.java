package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import com.api.gestion_tareas.domain.model.Usuario;
import com.api.gestion_tareas.domain.port.out.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Usuario guardar(Usuario usuario) {
        return UsuarioMapper.toDomain(
                usuarioJpaRepository.save(UsuarioMapper.toEntity(usuario))
        );
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioJpaRepository.findByEmail(email)
                .map(UsuarioMapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioJpaRepository.findById(id)
                .map(UsuarioMapper::toDomain);
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioJpaRepository.findAll()
                .stream()
                .map(UsuarioMapper::toDomain)
                .toList();
    }

}
