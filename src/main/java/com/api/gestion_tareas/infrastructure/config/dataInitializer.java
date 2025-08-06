package com.api.gestion_tareas.infrastructure.config;

import com.api.gestion_tareas.infrastructure.adapter.out.jpa.UsuarioEntity;
import com.api.gestion_tareas.infrastructure.adapter.out.jpa.UsuarioJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Set;

@Configuration
public class dataInitializer {
    @Bean
    CommandLineRunner initUsers(UsuarioJpaRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                // Usuario Admin
                UsuarioEntity admin = UsuarioEntity.builder()
                        .nombre("Admin")
                        .email("admin@gmail.com")
                        .password(passwordEncoder.encode("admin123"))
                        .roles(Set.of("ROLE_adm"))
                        .build();

                // Usuario Normal
                UsuarioEntity user = UsuarioEntity.builder()
                        .nombre("User")
                        .email("user@gmail.com")
                        .password(passwordEncoder.encode("user123"))
                        .roles(Set.of("ROLE_user"))
                        .build();

                usuarioRepository.save(admin);
                usuarioRepository.save(user);

                System.out.println("✅ Usuarios inicializados correctamente");
            } else {
                System.out.println("ℹ️ Usuarios ya existen en la base de datos");
            }
        };
    }

}
