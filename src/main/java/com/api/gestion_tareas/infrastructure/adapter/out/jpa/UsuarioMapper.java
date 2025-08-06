package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import com.api.gestion_tareas.domain.model.Usuario;
//
//@Mapper
public class UsuarioMapper {
    public static Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(
                entity.getId(),
                entity.getNombre(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getRoles()
        );
    }

    public static UsuarioEntity toEntity(Usuario usuario) {
        return UsuarioEntity.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .password(usuario.getPassword())
                .roles(usuario.getRoles())
                .build();
    }
}
