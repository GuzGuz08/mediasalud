package com.gestioncitas.medisalud.repository;

import com.gestioncitas.medisalud.entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface PacienteRepository extends JpaRepository<PacienteEntity, Long> {
    
    Optional<PacienteEntity> findByDocumentoIdentidad(String documentoIdentidad);
    
    boolean existsByDocumentoIdentidad(String documentoIdentidad);
}