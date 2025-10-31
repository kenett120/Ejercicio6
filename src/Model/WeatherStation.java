package Model;

import java.util.*;

/**
 * Clase: WeatherStation
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Estación meteorológica que mide variables del ambiente.
 */
public class WeatherStation extends Device implements Medible, Registrable {
    private Random rnd = new Random();
    private String registro = "";

    public WeatherStation(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public double medir() {
        return 15 + rnd.nextDouble() * 15; // Temperatura ambiente
    }

    @Override
    public Map<String, Double> leerMediciones() {
        Map<String, Double> m = new HashMap<>();
        m.put("temperatura", medir());
        m.put("humedad", 30 + rnd.nextDouble() * 70);
        m.put("viento", rnd.nextDouble() * 20);
        return m;
    }

    @Override
    public void registrar() {
        registro = "Registro clima - temperatura: " + medir();
    }

    @Override
    public String obtenerRegistro() {
        return registro.isEmpty() ? "Sin registros" : registro;
    }

    @Override
    public String toString() {
        return "WeatherStation - " + super.toString();
    }
}

