/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_equipos_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
import java.time.LocalDate;
import java.time.LocalTime;

public class PrestamoDocente extends Prestamo {
    private String nombreDocente;

    public PrestamoDocente(int id, Equipo equipo, LocalDate fechaPrestamo,
                           LocalTime horaInicio, LocalTime horaFin, String nombreDocente) {
        super(id, equipo, fechaPrestamo, horaInicio, horaFin);
        this.nombreDocente = nombreDocente;
    }

    @Override
    public boolean validar() {
        return super.validar() && nombreDocente != null && !nombreDocente.isEmpty();
    }

    @Override
    public String toString() {
        return "PrestamoDocente -> ID:" + id + ", Docente:" + nombreDocente + ", " + super.toString();
    }
}