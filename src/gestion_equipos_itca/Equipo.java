/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion_equipos_itca;

/**
 *
 * @author DANIEL CASTILLO
 */
public class Equipo implements Validable {
    private int id;
    private String nombre;
    private TipoEquipo tipo;
    private boolean disponible;

    public Equipo(int id, String nombre, TipoEquipo tipo, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoEquipo getTipo() { return tipo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public boolean validar() {
        return nombre != null && !nombre.isEmpty();
    }

    @Override
    public String toString() {
        return id + " | " + nombre + " | " + tipo + " | " + (disponible ? "Disponible" : "Ocupado");
    }
}
