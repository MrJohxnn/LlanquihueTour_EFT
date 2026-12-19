package model;

import java.time.LocalTime;

/**
 * Clase que representa una actividad dentro de un itinerario turístico.
 *
 * Incluye el horario, la descripción de la actividad
 * y el guía turístico responsable.
 *
 * @author Hxru
 */
public class Itinerario {

    private String actividad;
    private LocalTime horaInicio;
    private LocalTime horaTermino;
    private GuiaTuristico responsable;

    /**
     * Constructor de la clase Itinerario.
     *
     * @param actividad Actividad turística.
     * @param horaInicio Hora de inicio.
     * @param horaTermino Hora de término.
     * @param responsable Guía turístico responsable.
     */
    public Itinerario(String actividad,
                      LocalTime horaInicio,
                      LocalTime horaTermino,
                      GuiaTuristico responsable) {

        if (horaInicio == null || horaTermino == null
                || !horaTermino.isAfter(horaInicio)) {
            throw new IllegalArgumentException(
                    "El horario de la actividad no es válido.");
        }

        this.actividad = actividad;
        this.horaInicio = horaInicio;
        this.horaTermino = horaTermino;
        this.responsable = responsable;
    }

    /**
     * Obtiene la descripción de la actividad.
     * @return La descripción de la actividad.
     */
    public String getActividad() {
        return actividad;
    }

    /**
     * Actualiza la descripción de la actividad.
     * @param actividad Nuevo valor de la descripción de la actividad.
     */
    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    /**
     * Obtiene la hora de inicio.
     * @return La hora de inicio.
     */
    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    /**
     * Actualiza la hora de inicio.
     * @param horaInicio Nuevo valor de la hora de inicio.
     * @throws IllegalArgumentException Si el valor no es válido.
     */
    public void setHoraInicio(LocalTime horaInicio) {

        if (horaInicio == null
                || !horaInicio.isBefore(horaTermino)) {
            throw new IllegalArgumentException(
                    "La hora de inicio no es válida.");
        }

        this.horaInicio = horaInicio;
    }

    /**
     * Obtiene la hora de término.
     * @return La hora de término.
     */
    public LocalTime getHoraTermino() {
        return horaTermino;
    }

    /**
     * Actualiza la hora de término.
     * @param horaTermino Nuevo valor de la hora de término.
     * @throws IllegalArgumentException Si el valor no es válido.
     */
    public void setHoraTermino(LocalTime horaTermino) {

        if (horaTermino == null
                || !horaTermino.isAfter(horaInicio)) {
            throw new IllegalArgumentException(
                    "La hora de término no es válida.");
        }

        this.horaTermino = horaTermino;
    }

    /**
     * Obtiene el guía responsable.
     * @return El guía responsable.
     */
    public GuiaTuristico getResponsable() {
        return responsable;
    }

    /**
     * Actualiza el guía responsable.
     * @param responsable Nuevo valor de el guía responsable.
     */
    public void setResponsable(GuiaTuristico responsable) {
        this.responsable = responsable;
    }

    /**
     * Obtiene la información de la actividad turística.
     *
     * @return Descripción del itinerario.
     */
    @Override
    public String toString() {

        return horaInicio + " - " + horaTermino
                + " | " + actividad
                + " | Guía: "
                + (responsable != null
                ? responsable.getNombre() + " "
                + responsable.getApellido()
                : "Sin asignar");
    }
}