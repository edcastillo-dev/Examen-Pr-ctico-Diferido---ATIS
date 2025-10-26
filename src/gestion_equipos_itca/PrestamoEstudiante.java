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

public class PrestamoEstudiante extends Prestamo {
    private String carnet;

    public PrestamoEstudiante(int id, Equipo equipo, LocalDate fechaPrestamo,
                              LocalTime horaInicio, LocalTime horaFin, String carnet) {
        super(id, equipo, fechaPrestamo, horaInicio, horaFin);
        this.carnet = carnet;
    }

    @Override
    public boolean validar() {
        return super.validar() && carnet != null && !carnet.isEmpty();
    }

    @Override
    public String toString() {
        return "PrestamoEstudiante -> ID:" + id + ", Carnet:" + carnet + ", " + super.toString();
    }
}
