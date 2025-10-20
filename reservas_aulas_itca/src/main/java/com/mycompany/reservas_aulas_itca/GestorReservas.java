/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas_aulas_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

public class GestorReservas {
    private List<Reserva> reservas = new ArrayList<>();

    public void menuReservas(Scanner sc, GestorAulas gestorAulas) {
        int op;
        do {
            System.out.println("\n--- GESTION DE RESERVAS ---");
            System.out.println("1. Registrar reserva");
            System.out.println("2. Listar reservas");
            System.out.println("3. Cancelar reserva");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> registrarReserva(sc, gestorAulas);
                case 2 -> listarReservas();
                case 3 -> cancelarReserva(sc);
            }
        } while (op != 0);
    }

    public void registrarReserva(Scanner sc, GestorAulas gestorAulas) {
        System.out.print("ID Aula: ");
        Aula aula = gestorAulas.buscarAulaPorId(sc.nextLine());
        if (aula == null) {
            System.out.println("Aula no encontrada.");
            return;
        }

        System.out.print("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        System.out.print("Hora inicio (HH:MM): ");
        LocalTime hi = LocalTime.parse(sc.nextLine());
        System.out.print("Hora fin (HH:MM): ");
        LocalTime hf = LocalTime.parse(sc.nextLine());
        System.out.print("Responsable: ");
        String resp = sc.nextLine();

        System.out.println("Tipo de reserva: 1=Clase, 2=Evento, 3=Practica");
        int tipo = sc.nextInt(); sc.nextLine();

        try {
            Reserva r;
            switch (tipo) {
                case 1 -> {
                    System.out.print("Materia: ");
                    String mat = sc.nextLine();
                    r = new ReservaClase(aula, fecha, hi, hf, resp, mat);
                }
                case 2 -> {
                    System.out.print("Tipo evento (1=CONFERENCIA,2=TALLER,3=REUNION): ");
                    TipoEvento te = TipoEvento.values()[sc.nextInt()-1]; sc.nextLine();
                    r = new ReservaEvento(aula, fecha, hi, hf, resp, te);
                }
                case 3 -> {
                    System.out.print("Nombre laboratorio: ");
                    String lab = sc.nextLine();
                    r = new ReservaPractica(aula, fecha, hi, hf, resp, lab);
                }
                default -> { System.out.println("Tipo no valido."); return; }
            }

            validarConflictos(r);
            r.validar();
            reservas.add(r);
            System.out.println("Reserva creada correctamente.");
        } catch (ExcepcionValidacion e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void validarConflictos(Reserva nueva) throws ExcepcionValidacion {
        for (Reserva r : reservas) {
            if (r.getAula().equals(nueva.getAula()) && r.getFecha().equals(nueva.getFecha())
                && r.getEstado().equals("ACTIVA")
                && !(nueva.getHoraFin().isBefore(r.getHoraInicio()) || nueva.getHoraInicio().isAfter(r.getHoraFin()))) {
                throw new ExcepcionValidacion("Conflicto de horario con otra reserva activa.");
            }
        }
    }

    public void listarReservas() {
        reservas.forEach(System.out::println);
    }

    public void cancelarReserva(Scanner sc) {
        System.out.print("Ingrese nombre del responsable: ");
    String resp = sc.nextLine().trim().toLowerCase();

    boolean encontrada = false;

    for (Reserva r : reservas) {
        if (r.getResponsable().trim().toLowerCase().equals(resp)) {
            r.cancelar();
            encontrada = true;
        }
    }

    if (encontrada)
        System.out.println("Reservas canceladas para: " + resp);
    else
        System.out.println("No se encontro ninguna reserva activa con ese responsable.");
    }

    public void generarReportes() {
        System.out.println("\n--- REPORTE: Top 3 Aulas con mas reservas ---");
        reservas.stream()
            .collect(Collectors.groupingBy(r -> r.getAula().getNombre(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(3)
            .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue() + " reservas"));
    }
}
