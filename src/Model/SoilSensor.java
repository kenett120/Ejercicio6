package Model;

import java.util.*;

/**
 * Clase: SoilSensor
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Sensor de suelo que mide humedad y temperatura.
 */
public class SoilSensor extends Device implements Medible {
    private Random rnd = new Random();

    public SoilSensor(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public double medir() {
        return 20 + rnd.nextDouble() * 60; // 20% - 80%
    }

    @Override
    public Map<String, Double> leerMediciones() {
        Map<String, Double> m = new HashMap<>();
        m.put("humedad", medir());
        m.put("temperatura_suelo", 10 + rnd.nextDouble() * 20);
        return m;
    }

    @Override
    public String toString() {
        return "SoilSensor - " + super.toString();
    }
}

