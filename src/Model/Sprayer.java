package Model;

/**
 * Clase: Sprayer
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Rociador agrícola que puede activarse o detenerse.
 */
public class Sprayer extends Device implements Accionable {
    public Sprayer(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public void ejecutarAccion(String accion) {}
    @Override
    public void ejecutarAccion(String accion, double intensidad) {}

    @Override
    public String toString() {
        return "Sprayer - " + super.toString();
    }
}

