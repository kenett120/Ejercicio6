package Model;

import java.util.*;

/**
 * Clase: BasicSensor
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Sensor genérico configurable (PH, luz, etc.).
 */
public class BasicSensor extends Device implements Medible {
    private String tipo;
    private Random rnd = new Random();

    public BasicSensor(String id, String nombre, String fabricante, double consumo, String tipo) {
        super(id, nombre, fabricante, consumo);
        this.tipo = tipo;
    }

    @Override
    public double medir() {
        return rnd.nextDouble() * 100;
    }

    @Override
    public Map<String, Double> leerMediciones() {
        Map<String, Double> m = new HashMap<>();
        m.put(tipo, medir());
        return m;
    }

    @Override
    public String toString() {
        return "BasicSensor(" + tipo + ") - " + super.toString();
    }
}

