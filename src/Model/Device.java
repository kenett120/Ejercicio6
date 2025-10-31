package Model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Proyecto: Ejercicio 6 – Interfaces (Cooperativa Agro-Tecnológica)
 * Clase: Device (abstracta)
 * Autor: Kenett Ortega
 * Carné: 25777
 * Fecha: 31/10/2025
 *
 * Descripción:
 * Clase base que representa un dispositivo genérico.
 * Implementa Comparable para permitir ordenar por consumo eléctrico.
 */
public abstract class Device implements Comparable<Device> {
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico;
    protected LocalDateTime fechaRegistro;

    public Device(String id, String nombre, String fabricante, double consumoElectrico) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.fechaRegistro = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoElectrico() { return consumoElectrico; }

    @Override
    public int compareTo(Device other) {
        return Double.compare(this.consumoElectrico, other.consumoElectrico);
    }

    @Override
    public String toString() {
        return String.format("%s (ID:%s) - Fabricante: %s - Consumo: %.2fW - Registrado: %s",
                nombre, id, fabricante, consumoElectrico, fechaRegistro);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Device)) return false;
        Device device = (Device) o;
        return Objects.equals(id, device.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

