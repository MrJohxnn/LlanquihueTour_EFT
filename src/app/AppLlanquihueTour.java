package app;

import data.GestorEntidades;
import ui.MenuPrincipal;

/**
 * Clase principal de la aplicación Llanquihue Tour.
 *
 * Permite iniciar la interfaz gráfica para registrar,
 * listar y consultar el resumen de las entidades.
 *
 * @author Hxru
 * @version 3.0
 */
public class AppLlanquihueTour {

    /**
     * Punto de entrada principal de la aplicación.
     *
     * Inicializa el gestor de entidades y muestra
     * el menú principal.
     *
     * @param args Argumentos recibidos desde la línea de comandos.
     */
    public static void main(String[] args) {

        GestorEntidades gestor = new GestorEntidades();

        MenuPrincipal menu = new MenuPrincipal(gestor);

        menu.mostrarMenu();
    }
}
