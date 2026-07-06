package com.gestioncitas.medisalud.repository;

import com.gestioncitas.medisalud.entity.CitaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface CitaRepository extends JpaRepository<CitaEntity, Long> {
    
    
    List<CitaEntity> findByPacienteId(Long pacienteId);
    
    
    List<CitaEntity> findByMedicoId(Long medicoId);
    
    
    List<CitaEntity> findByEstado(String estado);
}