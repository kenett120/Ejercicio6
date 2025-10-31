package Model;

/**
 * Clase: IrrigationValve
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Válvula de riego que se puede abrir o cerrar mediante acciones.
 */
public class IrrigationValve extends Device implements Accionable {
    private boolean abierto = false;

    public IrrigationValve(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public void ejecutarAccion(String accion) {
        if ("open".equalsIgnoreCase(accion)) abierto = true;
        else if ("close".equalsIgnoreCase(accion)) abierto = false;
        else if ("toggle".equalsIgnoreCase(accion)) abierto = !abierto;
    }

    @Override
    public void ejecutarAccion(String accion, double intensidad) {
        ejecutarAccion(accion);
    }

    @Override
    public String toString() {
        return "IrrigationValve - " + super.toString() + " - Estado: " + (abierto ? "Abierto" : "Cerrado");
    }
}

