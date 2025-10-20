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

public class ReservaClase extends Reserva {
    private String materia;

    public ReservaClase(Aula aula, LocalDate fecha, LocalTime inicio, LocalTime fin, String responsable, String materia) {
        super(aula, fecha, inicio, fin, responsable);
        this.materia = materia;
    }

    @Override
    public void validar() throws ExcepcionValidacion {
        if (aula.getTipo() == TipoAula.AUDITORIO)
            throw new ExcepcionValidacion("Las clases no pueden reservar auditorios.");
    }

    @Override
    public String getTipoReserva() {
        return "CLASE";
    }
}
