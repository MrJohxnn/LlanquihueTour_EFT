package app;

import data.GestorEntidades;
import data.CargarPersonas;
import service.GestionTuristica;
import ui.VentanaPrincipal;

import javax.swing.SwingUtilities;

/**
 * Clase principal de Llanquihue Tour.
 *
 * @author Hxru
 * @version 4.0
 */
public class AppLlanquihueTour {

    /** Construye la clase de entrada de la aplicación. */
    public AppLlanquihueTour() {
    }

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args Argumentos de ejecución.
     */
    public static void main(String[] args) {

        GestorEntidades gestor = new GestorEntidades();

        GestionTuristica gestionTuristica =
                new GestionTuristica();

        CargarPersonas cargador = new CargarPersonas();

        cargador.cargarArchivo("personas.txt", gestor);

        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(
                            gestor, gestionTuristica);

            ventana.setVisible(true);
        });
    }
}