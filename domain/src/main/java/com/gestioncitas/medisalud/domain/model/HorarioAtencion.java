package com.gestioncitas.medisalud.domain.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class HorarioAtencion {
    
    private static final LocalTime HORA_INICIO_SEMANA = LocalTime.of(8, 0);
    private static final LocalTime HORA_FIN_SEMANA = LocalTime.of(18, 0);
    private static final LocalTime HORA_INICIO_SABADO = LocalTime.of(8, 0);
    private static final LocalTime HORA_FIN_SABADO = LocalTime.of(13, 0);
    
    private HorarioAtencion() {}
    
    public static boolean esDiaNoAtencion(DayOfWeek dia) {
        return dia == DayOfWeek.SUNDAY;
    }
    
    public static String getMensajeNoAtencion(DayOfWeek dia) {
        if (dia == DayOfWeek.SUNDAY) {
            return "No hay atención los domingos";
        }
        return "No hay atención en este día";
    }
    
    public static boolean estaEnHorarioAtencion(DayOfWeek dia, LocalTime hora) {
        if (dia == DayOfWeek.SATURDAY) {
            return !hora.isBefore(HORA_INICIO_SABADO) && !hora.isAfter(HORA_FIN_SABADO);
        }
        if (dia == DayOfWeek.SUNDAY) {
            return false;
        }
        return !hora.isBefore(HORA_INICIO_SEMANA) && !hora.isAfter(HORA_FIN_SEMANA);
    }
    
    public static LocalTime getHoraInicio(DayOfWeek dia) {
        if (dia == DayOfWeek.SATURDAY) {
            return HORA_INICIO_SABADO;
        }
        return HORA_INICIO_SEMANA;
    }
    
    public static LocalTime getHoraFin(DayOfWeek dia) {
        if (dia == DayOfWeek.SATURDAY) {
            return HORA_FIN_SABADO;
        }
        return HORA_FIN_SEMANA;
    }
    
    public static void validarFranja30Minutos(LocalTime hora) {
        int minutos = hora.getMinute();
        if (minutos != 0 && minutos != 30) {
            throw new IllegalArgumentException(
                "Las citas solo pueden programarse en franjas de 30 minutos (hora:00 o hora:30)"
            );
        }
    }
}