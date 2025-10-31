package Model;

/**
 * Proyecto: Ejercicio 6 – Interfaces (Cooperativa Agro-Tecnológica)
 * Clase: Accionable
 * Autor: Kenett Ortega
 * Carné: 25777
 * Fecha: 31/10/2025
 *
 * Descripción:
 * Interface para dispositivos capaces de ejecutar acciones controladas.
 */
public interface Accionable {
    void ejecutarAccion(String accion);
    void ejecutarAccion(String accion, double intensidad); // Overloading
}
