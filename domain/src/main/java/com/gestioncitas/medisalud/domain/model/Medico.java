package com.gestioncitas.medisalud.domain.model;

import java.util.Objects;
import java.util.regex.Pattern;


public class Medico extends BaseEntity {
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private String nombreCompleto;
    private String especialidad;
    private String telefono;
    private String email;
    
    public Medico() {}
    
    public Medico(Long id, String nombreCompleto, String especialidad, 
                  String telefono, String email) {
        super(id);
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
    }

    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    
    
    public void validar() {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio");
        }
        if (nombreCompleto.length() < 3 || nombreCompleto.length() > 100) {
            throw new IllegalArgumentException("El nombre debe tener entre 3 y 100 caracteres");
        }
        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }
        if (telefono != null && !telefono.isBlank()) {

            String digitos = telefono.replaceAll("\\D", "");
            if (digitos.length() < 7) {
                throw new IllegalArgumentException("El teléfono debe tener al menos 7 dígitos");
            }
        }
        if (email != null && !email.isBlank()) {
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException("El formato del email no es válido");
            }
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Medico medico = (Medico) o;
        return email != null && email.equals(medico.email);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), email);
    }
    
    @Override
    public String toString() {
        return "Medico{id=" + id + ", nombre='" + nombreCompleto + "', especialidad='" + especialidad + "'}";
    }
}