/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reservas_aulas_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.util.*;

public class GestorAulas {
    private List<Aula> aulas = new ArrayList<>();

    public void menuAulas(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- GESTION DE AULAS ---");
            System.out.println("1. Registrar aula");
            System.out.println("2. Listar aulas");
            System.out.println("3. Modificar aula");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> registrarAula(sc);
                case 2 -> listarAulas();
                case 3 -> modificarAula(sc);
            }
        } while (op != 0);
    }

    public void registrarAula(Scanner sc) {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo (1=TEORICA,2=LAB,3=AUDITORIO): ");
        int t = sc.nextInt(); sc.nextLine();
        TipoAula tipo = TipoAula.values()[t-1];
        System.out.print("Capacidad: ");
        int cap = sc.nextInt(); sc.nextLine();

        aulas.add(new Aula(id, nombre, tipo, cap));
        System.out.println("Aula registrada.");
    }

    public void listarAulas() {
        aulas.forEach(System.out::println);
    }

    public void modificarAula(Scanner sc) {
        System.out.print("Ingrese ID del aula: ");
        String id = sc.nextLine();
        for (Aula a : aulas) {
            if (a.getId().equals(id)) {
                System.out.print("Nuevo nombre: ");
                a.setNombre(sc.nextLine());
                System.out.print("Nueva capacidad: ");
                a.setCapacidad(sc.nextInt());
                sc.nextLine();
                System.out.println("Aula modificada.");
                return;
            }
        }
        System.out.println("Aula no encontrada.");
    }

    public Aula buscarAulaPorId(String id) {
        return aulas.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Aula> getAulas() {
        return aulas;
    }
}
