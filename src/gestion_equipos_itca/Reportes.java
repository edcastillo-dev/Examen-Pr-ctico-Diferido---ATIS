/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_equipos_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.util.*;
import java.io.*;

public class Reportes {
    private GestionEquipos gestionEquipos;
    private GestionPrestamos gestionPrestamos;

    public Reportes(GestionEquipos gEq, GestionPrestamos gPr) {
        this.gestionEquipos = gEq;
        this.gestionPrestamos = gPr;
    }

    public void mostrarReportes() {
        System.out.println("\n=== Reportes ===");
        System.out.println("1. Top 3 equipos mas solicitados");
        System.out.println("2. Prestamos activos por tipo de equipo");
        System.out.println("3. Porcentaje de uso de los equipos");
        System.out.print("Seleccione opcion: ");
        Scanner sc = new Scanner(System.in);
        int op = sc.nextInt();

        switch (op) {
            case 1: top3Equipos(); break;
            case 2: prestamosPorTipo(); break;
            case 3: porcentajeUso(); break;
            default: System.out.println("Opcion invalida");
        }
    }

    private void top3Equipos() {
        Map<String, Long> conteo = new HashMap<>();
        for (Prestamo p : gestionPrestamos.getPrestamos()) {
            conteo.merge(p.getEquipo().getNombre(), 1L, Long::sum);
        }
        System.out.println("Top 3 equipos mas solicitados:");
        conteo.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue() + " prestamos"));
    }

    private void prestamosPorTipo() {
        Map<TipoEquipo, Long> conteo = new HashMap<>();
        for (Prestamo p : gestionPrestamos.getPrestamos()) {
            if (p.getEstado() == EstadoPrestamo.EN_PRESTAMO)
                conteo.merge(p.getEquipo().getTipo(), 1L, Long::sum);
        }
        System.out.println("Prestamos activos por tipo:");
        conteo.forEach((tipo, cant) -> System.out.println(tipo + ": " + cant));
    }

    private void porcentajeUso() {
        List<Equipo> equipos = gestionEquipos.getEquipos();
        List<Prestamo> prestamos = gestionPrestamos.getPrestamos();

        if (equipos.isEmpty()) {
            System.out.println("No hay equipos registrados.");
            return;
        }

        long totalHoras = 0;
        for (Prestamo p : prestamos) {
            totalHoras += p.calcularHorasUso();
        }

        double promedioHorasPorEquipo = (double) totalHoras / equipos.size();
        double porcentaje = (promedioHorasPorEquipo / 8.0) * 100; // Asumiendo 8 horas de disponibilidad diaria

        System.out.println("Porcentaje de uso estimado: " + String.format("%.2f", porcentaje) + "%");
        System.out.println("(Basado en horas promedio de prestamo por equipo)");
    }
}
