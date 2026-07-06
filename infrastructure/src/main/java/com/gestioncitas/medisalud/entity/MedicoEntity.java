package com.gestioncitas.medisalud.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "medicos")
public class MedicoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nombre_completo", nullable = false, length = 100)
    private String nombreCompleto;
    
    @Column(name = "especialidad", nullable = false, length = 100)
    private String especialidad;
    
    @Column(length = 20)
    private String telefono;
    
    @Column(length = 150)
    private String email;
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}