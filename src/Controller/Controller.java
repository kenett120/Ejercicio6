package Controller;

import Model.*;
import Visual.ConsoleView;
import java.util.*;

/**
 * Clase: Controller
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Controla la lógica del programa y comunica la vista con el modelo.
 */
public class Controller {
    private Catalog catalog;
    private ConsoleView view;

    public Controller(Catalog catalog, ConsoleView view) {
        this.catalog = catalog;
        this.view = view;
    }

    public void init() { catalog.initDefaultCatalog(); }
    public void listarTodos() { view.mostrarLista(catalog.getAll()); }
    public void buscarPorId(String id) { view.mostrarBusquedaPorId(catalog.buscarPorId(id)); }
    public void buscarPorNombre(String nombre) { view.mostrarLista(catalog.buscarPorNombre(nombre)); }
    public void ordenarPorConsumo(boolean asc) {
        catalog.ordenarPorConsumo(asc);
        view.mostrarLista(catalog.getAll());
    }
}

