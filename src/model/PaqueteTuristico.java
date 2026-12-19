package model;

import java.util.ArrayList;

/**
 * Clase que representa un paquete turístico de Llanquihue Tour.
 *
 * Administra sus actividades, precio y disponibilidad de cupos.
 *
 * @author Hxru
 */
public class PaqueteTuristico {

    private String codigo;
    private String nombre;
    private int precio;
    private int cuposTotales;
    private int cuposReservados;
    private ArrayList<Itinerario> itinerarios;

    /**
     * Constructor de la clase PaqueteTuristico.
     *
     * @param codigo Código identificador del paquete.
     * @param nombre Nombre del paquete turístico.
     * @param precio Precio por pasajero.
     * @param cuposTotales Capacidad máxima de pasajeros.
     */
    public PaqueteTuristico(String codigo, String nombre,
                            int precio, int cuposTotales) {

        this.codigo = codigo;
        this.nombre = nombre;
        setPrecio(precio);
        setCuposTotales(cuposTotales);
        this.cuposReservados = 0;
        this.itinerarios = new ArrayList<>();
    }

    /**
     * Obtiene el código identificador.
     * @return El código identificador.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Actualiza el código identificador.
     * @param codigo Nuevo valor de el código identificador.
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el nombre del paquete.
     * @return El nombre del paquete.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre del paquete.
     * @param nombre Nuevo valor de el nombre del paquete.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio por pasajero en pesos chilenos.
     * @return El precio por pasajero en pesos chilenos.
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Actualiza el precio por pasajero en pesos chilenos.
     * @param precio Nuevo valor de el precio por pasajero en pesos chilenos.
     * @throws IllegalArgumentException Si el valor no es válido.
     */
    public void setPrecio(int precio) {

        if (precio <= 0) {
            throw new IllegalArgumentException(
                    "El precio debe ser mayor a cero.");
        }

        this.precio = precio;
    }

    /**
     * Obtiene la capacidad total de pasajeros.
     * @return La capacidad total de pasajeros.
     */
    public int getCuposTotales() {
        return cuposTotales;
    }

    /**
     * Actualiza la capacidad total de pasajeros.
     * @param cuposTotales Nuevo valor de la capacidad total de pasajeros.
     * @throws IllegalArgumentException Si el valor no es válido.
     */
    public void setCuposTotales(int cuposTotales) {

        if (cuposTotales <= 0
                || cuposTotales < cuposReservados) {

            throw new IllegalArgumentException(
                    "La cantidad de cupos no es válida.");
        }

        this.cuposTotales = cuposTotales;
    }

    /**
     * Obtiene la cantidad de cupos reservados.
     * @return La cantidad de cupos reservados.
     */
    public int getCuposReservados() {
        return cuposReservados;
    }

    /**
     * Obtiene una copia de la colección de actividades.
     * @return Una copia de la colección de actividades.
     */
    public ArrayList<Itinerario> getItinerarios() {
        return new ArrayList<>(itinerarios);
    }

    /**
     * Calcula los cupos disponibles del paquete.
     *
     * @return Cantidad de cupos disponibles.
     */
    public int getCuposDisponibles() {
        return cuposTotales - cuposReservados;
    }

    /**
     * Agrega una actividad al paquete turístico.
     *
     * @param itinerario Actividad que se desea incorporar.
     */
    public void agregarItinerario(Itinerario itinerario) {
        if (itinerario == null) {
            throw new IllegalArgumentException("El itinerario no puede estar vacío.");
        }

        for (Itinerario existente : itinerarios) {
            if (itinerario.getHoraInicio().isBefore(existente.getHoraTermino())
                    && itinerario.getHoraTermino().isAfter(existente.getHoraInicio())) {
                throw new IllegalArgumentException("El horario se superpone con otra actividad.");
            }
        }

        itinerarios.add(itinerario);
        itinerarios.sort(java.util.Comparator.comparing(Itinerario::getHoraInicio));
    }

    /**
     * Comprueba si existen cupos suficientes.
     *
     * @param cantidad Cantidad de pasajeros.
     * @return true si existen cupos disponibles.
     */
    public boolean tieneDisponibilidad(int cantidad) {

        return cantidad > 0
                && cantidad <= getCuposDisponibles();
    }

    /**
     * Reserva cupos dentro del paquete turístico.
     *
     * @param cantidad Cantidad de pasajeros.
     */
    public void reservarCupos(int cantidad) {

        if (!tieneDisponibilidad(cantidad)) {

            throw new IllegalArgumentException(
                    "No existen cupos suficientes.");
        }

        cuposReservados += cantidad;
    }

    /**
     * Libera cupos previamente reservados.
     *
     * @param cantidad Cantidad de cupos que se liberan.
     */
    public void liberarCupos(int cantidad) {

        if (cantidad <= 0 || cantidad > cuposReservados) {

            throw new IllegalArgumentException(
                    "La cantidad de cupos no es válida.");
        }

        cuposReservados -= cantidad;
    }

    /**
     * Obtiene la información general del paquete turístico.
     *
     * @return Descripción del paquete.
     */
    @Override
    public String toString() {

        return codigo + " - " + nombre
                + "\nPrecio por pasajero: $" + precio
                + "\nCupos totales: " + cuposTotales
                + "\nCupos reservados: " + cuposReservados
                + "\nCupos disponibles: " + getCuposDisponibles()
                + "\nActividades: " + itinerarios.size();
    }
}