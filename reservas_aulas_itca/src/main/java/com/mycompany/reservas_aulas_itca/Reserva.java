/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas_aulas_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.time.LocalDate;
import java.time.LocalTime;

public abstract class Reserva implements Validable {
    protected Aula aula;
    protected LocalDate fecha;
    protected LocalTime horaInicio;
    protected LocalTime horaFin;
    protected String responsable;
    protected String estado;

    public Reserva(Aula aula, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String responsable) {
        this.aula = aula;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.responsable = responsable;
        this.estado = "ACTIVA";
    }

    public Aula getAula() { return aula; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public String getResponsable() { return responsable; }
    public String getEstado() { return estado; }

    public void cancelar() {
        this.estado = "CANCELADA";
    }

    public abstract String getTipoReserva();

    @Override
    public String toString() {
        return String.format("[%s] Aula: %s | Fecha: %s | %s-%s | Resp: %s | Estado: %s",
                getTipoReserva(), aula.getNombre(), fecha, horaInicio, horaFin, responsable, estado);
    }
}
