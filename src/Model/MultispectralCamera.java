package Model;

/**
 * Clase: MultispectralCamera
 * Autor: Kenett Ortega
 * Carné: 25777
 *
 * Descripción:
 * Cámara multispectral que genera registros de imagen.
 */
public class MultispectralCamera extends Device implements Registrable {
    private String registro = "";

    public MultispectralCamera(String id, String nombre, String fabricante, double consumo) {
        super(id, nombre, fabricante, consumo);
    }

    @Override
    public void registrar() {
        registro = "Imagen multispectral registrada a " + java.time.LocalDateTime.now();
    }

    @Override
    public String obtenerRegistro() {
        return registro.isEmpty() ? "Sin registros" : registro;
    }

    @Override
    public String toString() {
        return "MultispectralCamera - " + super.toString();
    }
}

