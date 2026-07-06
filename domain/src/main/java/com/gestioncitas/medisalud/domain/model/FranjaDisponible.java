package com.gestioncitas.medisalud.domain.model;

import java.time.LocalDateTime;


public class FranjaDisponible {
    
    private LocalDateTime inicio;
    private LocalDateTime fin;
    
    public FranjaDisponible(LocalDateTime inicio, LocalDateTime fin) {
        this.inicio = inicio;
        this.fin = fin;
    }
    
    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }
    
    public LocalDateTime getFin() { return fin; }
    public void setFin(LocalDateTime fin) { this.fin = fin; }
}