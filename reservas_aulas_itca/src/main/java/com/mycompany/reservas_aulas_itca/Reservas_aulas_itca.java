/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reservas_aulas_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.util.Scanner;

public class Reservas_aulas_itca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorAulas gestorAulas = new GestorAulas();
        GestorReservas gestorReservas = new GestorReservas();

        int opcion;
        do {
            System.out.println("\n===== GESTOR DE RESERVAS DE AULAS ITCA =====");
            System.out.println("1. Gestionar aulas");
            System.out.println("2. Gestionar reservas");
            System.out.println("3. Reportes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> gestorAulas.menuAulas(sc);
                case 2 -> gestorReservas.menuReservas(sc, gestorAulas);
                case 3 -> gestorReservas.generarReportes();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion invalida");
            }
        } while (opcion != 0);

        sc.close();
    }
}
