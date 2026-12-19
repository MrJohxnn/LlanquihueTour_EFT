package model;

import utiles.Rut;

/**
 * Clase que representa a un guía turístico de Llanquihue Tour.
 *
 * Hereda los datos personales de la clase Persona e incorpora
 * información sobre su código, especialidad e idioma.
 *
 * @author Hxru
 */
public class GuiaTuristico extends Persona {

    private String codigoGuia;
    private String especialidad;
    private String idioma;

    /**
     * Constructor de la clase GuiaTuristico.
     *
     * @param nombre Nombre del guía.
     * @param apellido Apellido del guía.
     * @param direccion Dirección del guía.
     * @param rut RUT del guía.
     * @param codigoGuia Código identificador del guía.
     * @param especialidad Especialidad del guía.
     * @param idioma Idioma del guía.
     */
    public GuiaTuristico(String nombre,
                         String apellido,
                         Direccion direccion,
                         Rut rut,
                         String codigoGuia,
                         String especialidad,
                         String idioma) {

        super(nombre, apellido, direccion, rut);

        this.codigoGuia = codigoGuia;
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    /**
     * Obtiene el código del guía.
     * @return Código del guía.
     */
    public String getCodigoGuia() {
        return codigoGuia;
    }

    /**
     * Modifica el código del guía.
     * @param codigoGuia Nuevo código del guía.
     */
    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    /**
     * Obtiene la especialidad del guía.
     * @return Especialidad del guía.
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Modifica la especialidad del guía.
     * @param especialidad Nueva especialidad.
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * Obtiene el idioma del guía.
     * @return Idioma del guía.
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * Modifica el idioma del guía.
     * @param idioma Nuevo idioma.
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * Obtiene un resumen de los datos personales
     * y específicos del guía turístico.
     *
     * @return Información del guía turístico registrado.
     */
    @Override
    public String toString() {
        return "- Guia Turistico - \n"
                + super.toString()
                + "\n Codigo Guia: " + codigoGuia
                + "\n Especialidad: " + especialidad
                + "\n Idioma: " + idioma;
    }
    /**
     * Obtiene el resumen de la entidad.
     * @return Información de la entidad.
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}