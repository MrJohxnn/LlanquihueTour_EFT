package excepciones;

/**
 * Excepción personalizada para identificar un RUT inválido.
 *
 * @author Hxru
 */
public class RutInvalidoException extends RuntimeException {

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}