package com.gestioncitas.medisalud.domain.model;

import java.util.Objects;
import java.util.regex.Pattern;


public class Paciente extends BaseEntity {
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private String nombreCompleto;
    private String documentoIdentidad;
    private String telefono;
    private String email;
    private String fechaNacimiento;
    
    public Paciente() {}
    
    public Paciente(Long id, String nombreCompleto, String documentoIdentidad, 
                    String telefono, String email, String fechaNacimiento) {
        super(id);
        this.nombreCompleto = nombreCompleto;
        this.documentoIdentidad = documentoIdentidad;
        this.telefono = telefono;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
    }

    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public void setDocumentoIdentidad(String documentoIdentidad) { this.documentoIdentidad = documentoIdentidad; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    
    
    public void validar() {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio");
        }
        if (nombreCompleto.length() < 3 || nombreCompleto.length() > 100) {
            throw new IllegalArgumentException("El nombre debe tener entre 3 y 100 caracteres");
        }
        if (documentoIdentidad == null || documentoIdentidad.isBlank()) {
            throw new IllegalArgumentException("El documento de identidad es obligatorio");
        }
        if (documentoIdentidad.length() < 7) {
            throw new IllegalArgumentException("El documento debe tener al menos 7 caracteres");
        }
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }
        String digitos = telefono.replaceAll("\\D", "");
        if (digitos.length() < 7) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 7 dígitos");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El email es obligatorio");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("El formato del email no es válido");
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Paciente paciente = (Paciente) o;
        return documentoIdentidad != null && documentoIdentidad.equals(paciente.documentoIdentidad);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), documentoIdentidad);
    }
    
    @Override
    public String toString() {
        return "Paciente{id=" + id + ", nombre='" + nombreCompleto + "', documento='" + documentoIdentidad + "'}";
    }
}