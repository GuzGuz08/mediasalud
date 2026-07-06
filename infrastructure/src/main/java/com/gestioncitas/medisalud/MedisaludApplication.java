package com.gestioncitas.medisalud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.gestioncitas.medisalud.entity")
@EnableJpaRepositories(basePackages = "com.gestioncitas.medisalud.repository")
public class MedisaludApplication {

	public static void main(String[] args) {
		SpringApplication.run(MedisaludApplication.class, args);
	}

}