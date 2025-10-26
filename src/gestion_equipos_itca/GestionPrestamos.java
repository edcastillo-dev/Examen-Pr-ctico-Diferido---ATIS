/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_equipos_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GestionPrestamos {
    private List<Prestamo> prestamos = new ArrayList<>();
    private final String ARCHIVO = "prestamos.txt";
    private GestionEquipos gestionEquipos;

    public GestionPrestamos(GestionEquipos gestionEquipos) {
        this.gestionEquipos = gestionEquipos;
        
    }

    private LocalTime leerHora(Scanner sc, String mensaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = sc.nextLine();
                return LocalTime.parse(entrada, formatter);
            } catch (Exception e) {
                System.out.println("Formato incorrecto. Use HH:mm (ejemplo 13:45)");
            }
        }
    }

    public void registrarPrestamoDocente(Scanner sc) {
        try {
            System.out.print("ID del prestamo: ");
            int id = sc.nextInt();
            sc.nextLine();
            gestionEquipos.listarEquipos();
            System.out.print("ID del equipo: ");
            int idEq = sc.nextInt();
            sc.nextLine();
            Equipo eq = gestionEquipos.buscarDisponible(idEq);

            System.out.print("Nombre del docente: ");
            String docente = sc.nextLine();

            LocalTime horaInicio = leerHora(sc, "Hora de inicio (HH:mm): ");
            LocalTime horaFin = leerHora(sc, "Hora de fin (HH:mm): ");

            Prestamo p = new PrestamoDocente(id, eq, LocalDate.now(), horaInicio, horaFin, docente);
            prestamos.add(p);
            guardarPrestamos();

            System.out.println("Prestamo registrado correctamente el " 
                + p.getFechaPrestamo() + " de " + horaInicio + " a " + horaFin);
        } catch (ExcepcionEquipoNoDisponible e) {
            System.out.println(e.getMessage());
        }
    }

    public void registrarPrestamoEstudiante(Scanner sc) {
        try {
            System.out.print("ID del prestamo: ");
            int id = sc.nextInt();
            sc.nextLine();
            gestionEquipos.listarEquipos();
            System.out.print("ID del equipo: ");
            int idEq = sc.nextInt();
            sc.nextLine();
            Equipo eq = gestionEquipos.buscarDisponible(idEq);

            System.out.print("Carnet del estudiante: ");
            String carnet = sc.nextLine();

            LocalTime horaInicio = leerHora(sc, "Hora de inicio (HH:mm): ");
            LocalTime horaFin = leerHora(sc, "Hora de fin (HH:mm): ");

            Prestamo p = new PrestamoEstudiante(id, eq, LocalDate.now(), horaInicio, horaFin, carnet);
            prestamos.add(p);
            guardarPrestamos();

            System.out.println("Prestamo registrado correctamente el " 
                + p.getFechaPrestamo() + " de " + horaInicio + " a " + horaFin);
        } catch (ExcepcionEquipoNoDisponible e) {
            System.out.println(e.getMessage());
        }
    }

    public void listarPrestamos() {
        System.out.println("=== Prestamos activos ===");
        boolean hayActivos = false;
        for (Prestamo p : prestamos) {
            if (p.getEstado() == EstadoPrestamo.EN_PRESTAMO) {
                System.out.println(p);
                hayActivos = true;
            }
        }
        if (!hayActivos) {
            System.out.println("No hay prestamos activos actualmente.");
        }
    }

    public void registrarDevolucion(Scanner sc) {
        listarPrestamos();
        System.out.print("\nIngrese ID del prestamo a devolver: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Prestamo p : prestamos) {
            if (p.getId() == id && p.getEstado() == EstadoPrestamo.EN_PRESTAMO) {
                p.devolver();
                guardarPrestamos();

                System.out.println("Devolucion registrada el " 
                    + p.getFechaDevolucion() + " a las " 
                    + p.getHoraDevolucionReal()+"\n");
                return;
            }
        }
        System.out.println("Prestamo no encontrado o ya fue devuelto. \n");
    }

    private void guardarPrestamos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Prestamo p : prestamos) {
                pw.println(p.getId() + "," + 
                           p.getEquipo().getId() + "," + 
                           p.getEstado() + "," + 
                           p.getFechaPrestamo() + "," + 
                           p.getHoraInicio() + "," + 
                           p.getHoraFin());
            }
        } catch (IOException e) {
            System.out.println("Error guardando prestamos.");
        }
    }

    

    public List<Prestamo> getPrestamos() { return prestamos; }
}
