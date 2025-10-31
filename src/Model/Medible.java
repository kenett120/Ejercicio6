package Model;

/**
 * Proyecto: Ejercicio 6 – Interfaces (Cooperativa Agro-Tecnológica)
 * Clase: Medible
 * Autor: Kenett Ortega
 * Carné: 25777
 * Fecha: 31/10/2025
 *
 * Descripción:
 * Interface que define el contrato para dispositivos capaces de realizar mediciones.
 */
import java.util.Map;

public interface Medible {
    double medir(); // Devuelve un valor principal medido
    Map<String, Double> leerMediciones(); // Devuelve varias mediciones (clave-valor)
}
