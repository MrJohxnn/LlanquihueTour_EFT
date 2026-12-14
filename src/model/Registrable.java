package model;

/**
 * Interfaz para las entidades registrables de Llanquihue Tour.
 *
 * Establece un comportamiento común que permite obtener
 * el resumen de diferentes tipos de entidades.
 *
 * @author Hxru
 */
public interface Registrable {

    /**
     * Obtiene un resumen de los datos de la entidad.
     * @return Resumen de la entidad registrada.
     */
    String mostrarResumen();
}