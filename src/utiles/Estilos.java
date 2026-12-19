package utiles;

import java.awt.Color;
import java.awt.Font;

/**
 * Define los colores y fuentes utilizados
 * en la interfaz gráfica de Llanquihue Tour.
 *
 * @author Hxru
 */
public final class Estilos {

    // Colores institucionales
    public static final Color AZUL =
            new Color(0, 149, 186);

    public static final Color AZUL_OSCURO =
            new Color(0, 108, 138);

    public static final Color VERDE =
            new Color(0, 132, 61);

    public static final Color NARANJA =
            new Color(230, 138, 22);

    // Colores de interfaz
    public static final Color MARFIL =
            new Color(250, 247, 239);

    public static final Color FONDO =
            new Color(241, 245, 247);

    public static final Color BLANCO =
            Color.WHITE;

    public static final Color TEXTO =
            new Color(51, 65, 85);

    public static final Color TEXTO_SECUNDARIO =
            new Color(100, 116, 139);

    public static final Color BORDE =
            new Color(218, 226, 232);

    public static final Color ROJO =
            new Color(190, 45, 45);

    // Fuentes
    public static final Font FUENTE_NORMAL =
            new Font("Segoe UI", Font.PLAIN, 13);

    public static final Font FUENTE_NEGRITA =
            new Font("Segoe UI", Font.BOLD, 13);

    public static final Font FUENTE_TITULO =
            new Font("Segoe UI", Font.BOLD, 26);

    public static final Font FUENTE_SUBTITULO =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font FUENTE_CONTADOR =
            new Font("Segoe UI", Font.BOLD, 28);

    /**
     * Impide la creación de instancias de esta clase.
     */
    private Estilos() {
    }
}