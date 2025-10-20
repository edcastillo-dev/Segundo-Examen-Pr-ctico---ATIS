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

public class ReservaPractica extends Reserva {
    private String laboratorio;

    public ReservaPractica(Aula aula, LocalDate fecha, LocalTime inicio, LocalTime fin, String responsable, String laboratorio) {
        super(aula, fecha, inicio, fin, responsable);
        this.laboratorio = laboratorio;
    }

    @Override
    public void validar() throws ExcepcionValidacion {
        if (aula.getTipo() != TipoAula.LABORATORIO)
            throw new ExcepcionValidacion("Las practicas solo pueden realizarse en laboratorios.");
    }

    @Override
    public String getTipoReserva() {
        return "PRACTICA";
    }
}
