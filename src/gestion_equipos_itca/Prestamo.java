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
import java.time.temporal.ChronoUnit;

public abstract class Prestamo implements Validable {
    protected int id;
    protected Equipo equipo;
    protected LocalDate fechaPrestamo;
    protected LocalDate fechaDevolucion;
    protected LocalTime horaInicio;
    protected LocalTime horaFin;
    protected LocalTime horaDevolucionReal;
    protected EstadoPrestamo estado;

    public Prestamo(int id, Equipo equipo, LocalDate fechaPrestamo,
                    LocalTime horaInicio, LocalTime horaFin) {
        this.id = id;
        this.equipo = equipo;
        this.fechaPrestamo = fechaPrestamo;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = EstadoPrestamo.EN_PRESTAMO;
    }

    public int getId() { return id; }
    public Equipo getEquipo() { return equipo; }
    public EstadoPrestamo getEstado() { return estado; }
    public void setEstado(EstadoPrestamo estado) { this.estado = estado; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public LocalTime getHoraDevolucionReal() { return horaDevolucionReal; }

    public void devolver() {
        this.fechaDevolucion = LocalDate.now();
        this.horaDevolucionReal = LocalTime.now().truncatedTo(ChronoUnit.MINUTES);

        if (horaDevolucionReal.isAfter(horaFin)) {
            this.estado = EstadoPrestamo.RETRASADO;
            System.out.println("Atencion: devolucion fuera de hora. Se marco como RETRASADO.");
        } else {
            this.estado = EstadoPrestamo.DEVUELTO;
        }
        equipo.setDisponible(true);
    }

    @Override
    public boolean validar() {
        return equipo != null && equipo.validar() && horaInicio != null && horaFin != null;
    }

    public long calcularHorasUso() {
        return ChronoUnit.HOURS.between(horaInicio, horaFin);
    }

    @Override
    public String toString() {
        return id + " | Equipo: " + equipo.getNombre() + 
               " | Fecha: " + fechaPrestamo + 
               " | Hora inicio: " + horaInicio + 
               " | Hora fin: " + horaFin + 
               " | Estado: " + estado;
    }
}
