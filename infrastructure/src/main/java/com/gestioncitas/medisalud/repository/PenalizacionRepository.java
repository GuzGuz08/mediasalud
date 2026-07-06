package com.gestioncitas.medisalud.repository;

import com.gestioncitas.medisalud.entity.PenalizacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PenalizacionRepository extends JpaRepository<PenalizacionEntity, Long> {
    
    List<PenalizacionEntity> findByPacienteId(Long pacienteId);
}