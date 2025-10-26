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
import java.util.*;

public class GestionEquipos {
    private List<Equipo> equipos = new ArrayList<>();
    private final String ARCHIVO = "equipos.txt";

    public GestionEquipos() {
        cargarEquipos();
    }

    public void registrarEquipo(Scanner sc) {
        System.out.print("Ingrese ID del equipo: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Tipos: 1-LAPTOP 2-PROYECTOR 3-KIT_ELECTRONICA 4-IMPRESORA 5-OTRO");
        int tipoOpcion = sc.nextInt();
        sc.nextLine();
        TipoEquipo tipo = TipoEquipo.values()[tipoOpcion - 1];

        Equipo e = new Equipo(id, nombre, tipo, true);
        if (e.validar()) {
            equipos.add(e);
            guardarEquipos();
            System.out.println("Equipo registrado correctamente.");
        } else {
            System.out.println("Datos invalidos.");
        }
    }

    public void modificarEquipo(Scanner sc) {

        System.out.print("Ingrese ID del equipo a modificar: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Equipo e : equipos) {
            if (e.getId() == id) {
                System.out.print("Nuevo nombre: ");
                String nombre = sc.nextLine();
                e.setNombre(nombre);
                System.out.println("Modificacion exitosa.");
               
                return;
            }
        }
        System.out.println("Equipo no encontrado.");
    }

    public void listarEquipos() {
        System.out.println("=== Lista de Equipos ===");
        for (Equipo e : equipos) System.out.println(e);
    }

    public Equipo buscarDisponible(int id) throws ExcepcionEquipoNoDisponible {
        for (Equipo e : equipos) {
            if (e.getId() == id) {
                if (!e.isDisponible()) throw new ExcepcionEquipoNoDisponible("Equipo no disponible");
                e.setDisponible(false);
                guardarEquipos();
                return e;
            }
        }
        return null;
    }

    private void guardarEquipos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Equipo e : equipos)
                pw.println(e.getId() + "," + e.getNombre() + "," + e.getTipo() + "," + e.isDisponible());
        } catch (IOException ex) {
            System.out.println("Error guardando archivo.");
        }
    }

    private void cargarEquipos() {
        File f = new File(ARCHIVO);
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                equipos.add(new Equipo(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        TipoEquipo.valueOf(parts[2]),
                        Boolean.parseBoolean(parts[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("Error cargando archivo.");
        }
    }

    public List<Equipo> getEquipos() { return equipos; }
}
