package excepciones;

/**
 * Excepción personalizada para identificar un RUT inválido.
 *
 * @author Hxru
 */
public class RutInvalidoException extends RuntimeException {

    /**
     * Construye una excepción con un detalle del RUT inválido.
     * @param mensaje Descripción de la causa del error.
     */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}