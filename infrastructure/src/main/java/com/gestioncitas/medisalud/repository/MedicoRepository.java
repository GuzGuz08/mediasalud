package com.gestioncitas.medisalud.repository;

import com.gestioncitas.medisalud.entity.MedicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface MedicoRepository extends JpaRepository<MedicoEntity, Long> {
    
    Optional<MedicoEntity> findByEmail(String email);
    
    boolean existsByEmail(String email);
}