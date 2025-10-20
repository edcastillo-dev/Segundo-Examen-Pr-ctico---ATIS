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

public class ReservaEvento extends Reserva {
    private TipoEvento tipoEvento;

    public ReservaEvento(Aula aula, LocalDate fecha, LocalTime inicio, LocalTime fin, String responsable, TipoEvento tipoEvento) {
        super(aula, fecha, inicio, fin, responsable);
        this.tipoEvento = tipoEvento;
    }

    @Override
    public void validar() throws ExcepcionValidacion {
        if (aula.getTipo() == TipoAula.TEORICA && tipoEvento == TipoEvento.CONFERENCIA)
            throw new ExcepcionValidacion("Las conferencias no se permiten en aulas teoricas.");
    }

    @Override
    public String getTipoReserva() {
        return "EVENTO (" + tipoEvento + ")";
    }
}
