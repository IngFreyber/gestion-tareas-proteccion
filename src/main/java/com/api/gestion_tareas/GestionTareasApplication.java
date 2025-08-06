package com.api.gestion_tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class GestionTareasApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionTareasApplication.class, args);
	}

}
