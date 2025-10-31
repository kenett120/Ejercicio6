package Main;

import Controller.Controller;
import Model.Catalog;
import Visual.ConsoleView;

/**
 * Clase: Main
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Punto de entrada de la aplicación (versión por consola).
 */
public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        ConsoleView view = new ConsoleView();
        Controller controller = new Controller(catalog, view);
        controller.init();

        boolean running = true;
        while (running) {
            view.mostrarMenu();
            int opcion = view.leerOpcion();
            switch (opcion) {
                case 1 -> controller.listarTodos();
                case 2 -> controller.buscarPorId(view.leerTexto("Ingrese ID: "));
                case 3 -> controller.buscarPorNombre(view.leerTexto("Ingrese nombre: "));
                case 4 -> controller.ordenarPorConsumo(true);
                case 5 -> controller.ordenarPorConsumo(false);
                case 6 -> running = false;
                default -> view.mostrarMensaje("Opción inválida.");
            }
            if (running) {
                view.mostrarMensaje("\nPresione Enter para continuar...");
                view.leerTexto("");
            }
        }
        view.mostrarMensaje("Saliendo del sistema. Gracias.");
    }
}
