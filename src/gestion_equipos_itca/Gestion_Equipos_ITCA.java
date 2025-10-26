/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion_equipos_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.util.Scanner;

public class Gestion_Equipos_ITCA {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionEquipos gestionEquipos = new GestionEquipos();
        GestionPrestamos gestionPrestamos = new GestionPrestamos(gestionEquipos);
        Reportes reportes = new Reportes(gestionEquipos, gestionPrestamos);

        int opcion;
        do {
            System.out.println("====== Sistema de Gestion de Prestamos ITCA ======");
            System.out.println("1. Gestion de Equipos");
            System.out.println("2. Gestion de Prestamos");
            System.out.println("3. Devoluciones");
            System.out.println("4. Reportes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    menuEquipos(sc, gestionEquipos);
                    break;
                case 2:
                    menuPrestamos(sc, gestionPrestamos);
                    break;
                case 3:
                    gestionPrestamos.registrarDevolucion(sc);
                    break;
                case 4:
                    reportes.mostrarReportes();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 5);
    }

    private static void menuEquipos(Scanner sc, GestionEquipos gestionEquipos) {
        int op;
        do {
            System.out.println("\n--- Gestion de Equipos ---");
            System.out.println("1. Registrar equipo");
            System.out.println("2. Modificar equipo");
            System.out.println("3. Listar equipos");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    gestionEquipos.registrarEquipo(sc);
                    break;
                case 2:
                    gestionEquipos.modificarEquipo(sc);
                    break;
                case 3:
                    gestionEquipos.listarEquipos();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (op != 4);
    }

    private static void menuPrestamos(Scanner sc, GestionPrestamos gestionPrestamos) {
        int op;
        do {
            System.out.println("\n--- Gestion de Prestamos ---");
            System.out.println("1. Registrar prestamo a docente");
            System.out.println("2. Registrar prestamo a estudiante");
            System.out.println("3. Listar prestamos activos");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    gestionPrestamos.registrarPrestamoDocente(sc);
                    break;
                case 2:
                    gestionPrestamos.registrarPrestamoEstudiante(sc);
                    break;
                case 3:
                    gestionPrestamos.listarPrestamos();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (op != 4);
    }   
}
