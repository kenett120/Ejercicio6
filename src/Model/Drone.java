package Model;

import java.util.Random;

/**
 * Clase: Drone
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Dron que puede ejecutar acciones y registrar datos.
 */
public class Drone extends Device implements Accionable, Registrable {
    private String registro = "";
    private Random rnd = new Random();

    public Drone(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public void ejecutarAccion(String accion) {
        if ("capture".equalsIgnoreCase(accion))
            registro = "Imagen capturada a " + java.time.LocalDateTime.now();
    }

    @Override
    public void ejecutarAccion(String accion, double intensidad) {
        ejecutarAccion(accion);
    }

    @Override
    public void registrar() {
        registro = "Batería: " + (50 + rnd.nextInt(50)) + "%";
    }

    @Override
    public String obtenerRegistro() {
        return registro.isEmpty() ? "Sin registros" : registro;
    }

    @Override
    public String toString() {
        return "Drone - " + super.toString();
    }
}

