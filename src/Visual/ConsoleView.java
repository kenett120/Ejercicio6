package Visual;

import Model.Device;
import java.util.*;

/**
 * Clase: ConsoleView
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Encargada de la interacción por consola con el usuario.
 */
public class ConsoleView {
    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("=== Menú Cooperativa Agro-Tecnológica ===");
        System.out.println("1) Listar todos los equipos");
        System.out.println("2) Buscar por ID");
        System.out.println("3) Buscar por nombre");
        System.out.println("4) Ordenar por consumo (ascendente)");
        System.out.println("5) Ordenar por consumo (descendente)");
        System.out.println("6) Salir");
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        try { return Integer.parseInt(scanner.nextLine()); }
        catch (NumberFormatException e) { return -1; }
    }

    public String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public void mostrarLista(List<Device> lista) {
        if (lista.isEmpty()) {
            System.out.println("[Sin resultados]");
            return;
        }
        System.out.println("------ Lista de dispositivos ------");
        lista.forEach(d -> System.out.println(d.toString()));
        System.out.println("-----------------------------------");
    }

    public void mostrarBusquedaPorId(Optional<Device> d) {
        if (d.isPresent())
            System.out.println("Encontrado: " + d.get().toString());
        else
            System.out.println("No se encontró dispositivo con ese ID.");
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}

