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
    /** Azul institucional. */
    public static final Color AZUL =
            new Color(0, 149, 186);

    /** Azul de encabezados y navegación. */
    public static final Color AZUL_OSCURO =
            new Color(0, 108, 138);

    /** Color de registro y estados positivos. */
    public static final Color VERDE =
            new Color(0, 132, 61);

    /** Color complementario institucional. */
    public static final Color NARANJA =
            new Color(230, 138, 22);

    // Colores de interfaz
    /** Fondo del encabezado institucional. */
    public static final Color MARFIL =
            new Color(250, 247, 239);

    /** Fondo general y filas alternadas. */
    public static final Color FONDO =
            new Color(241, 245, 247);

    /** Fondo blanco de los componentes. */
    public static final Color BLANCO =
            Color.WHITE;

    /** Color principal de texto. */
    public static final Color TEXTO =
            new Color(51, 65, 85);

    /** Color de información secundaria. */
    public static final Color TEXTO_SECUNDARIO =
            new Color(100, 116, 139);

    /** Color de bordes de campos y tablas. */
    public static final Color BORDE =
            new Color(218, 226, 232);

    /** Color de errores y cancelaciones. */
    public static final Color ROJO =
            new Color(190, 45, 45);

    // Fuentes
    /** Fuente de lectura general. */
    public static final Font FUENTE_NORMAL =
            new Font("Segoe UI", Font.PLAIN, 13);

    /** Fuente para etiquetas y botones. */
    public static final Font FUENTE_NEGRITA =
            new Font("Segoe UI", Font.BOLD, 13);

    /** Fuente de títulos principales. */
    public static final Font FUENTE_TITULO =
            new Font("Segoe UI", Font.BOLD, 26);

    /** Fuente de subtítulos y mensajes. */
    public static final Font FUENTE_SUBTITULO =
            new Font("Segoe UI", Font.PLAIN, 14);

    /** Fuente de indicadores numéricos. */
    public static final Font FUENTE_CONTADOR =
            new Font("Segoe UI", Font.BOLD, 28);

    /**
     * Impide la creación de instancias de esta clase.
     */
    private Estilos() {
    }
}