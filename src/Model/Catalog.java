package Model;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Clase: Catalog
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Contenedor polimórfico de dispositivos con métodos de búsqueda y ordenamiento.
 */
public class Catalog {
    private List<Device> items = new ArrayList<>();

    public List<Device> getAll() { return Collections.unmodifiableList(items); }
    public void add(Device d) { items.add(d); }

    public Optional<Device> buscarPorId(String id) {
        return items.stream().filter(d -> d.getId().equalsIgnoreCase(id)).findFirst();
    }

    public List<Device> buscarPorNombre(String nombre) {
        return items.stream()
                .filter(d -> d.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Device> buscar(Predicate<Device> p) {
        return items.stream().filter(p).collect(Collectors.toList());
    }

    public void ordenarPorConsumo(boolean asc) {
        if (asc) Collections.sort(items);
        else items.sort(Collections.reverseOrder());
    }

    public void initDefaultCatalog() {
        add(new SoilSensor("SS001", "Sensor Norte", "AgriTech", 1.5));
        add(new SoilSensor("SS002", "Sensor Sur", "AgriTech", 1.4));
        add(new WeatherStation("WS001", "Estación Central", "MeteoCorp", 5.0));
        add(new IrrigationValve("IV001", "Válvula A", "H2OControl", 3.0));
        add(new Sprayer("SP001", "Rociador Norte", "SprayIt", 4.5));
        add(new Drone("DR001", "Dron Alpha", "SkyFarm", 80.0));
        add(new MultispectralCamera("MC001", "Cámara Multi A", "CamTech", 12.0));
        add(new BasicSensor("BS001", "Sensor PH", "LabSense", 0.8, "ph"));
        add(new BasicSensor("BS002", "Sensor Luz", "Lumix", 0.6, "lux"));
        add(new WeatherStation("WS002", "Estación Sur", "MeteoCorp", 4.5));
    }
}

