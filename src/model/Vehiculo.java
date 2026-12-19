package model;

/**
 * Clase que representa a un vehículo de Llanquihue Tour.
 *
 * Almacena información sobre su identificación, características
 * y capacidad de pasajeros.
 *
 * Implementa directamente la interfaz Registrable.
 *
 * @author Hxru
 */
public class Vehiculo implements Registrable {

    private String patente;
    private String marca;
    private String modelo;
    private String tipoVehiculo;
    private int capacidad;

    /**
     * Constructor de la clase Vehiculo.
     *
     * @param patente Patente del vehículo.
     * @param marca Marca del vehículo.
     * @param modelo Modelo del vehículo.
     * @param tipoVehiculo Tipo de vehículo.
     * @param capacidad Capacidad de pasajeros.
     */
    public Vehiculo(String patente,
                    String marca,
                    String modelo,
                    String tipoVehiculo,
                    int capacidad) {

        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.tipoVehiculo = tipoVehiculo;
        this.capacidad = capacidad;
    }

    /**
     * Obtiene la patente del vehículo.
     * @return Patente del vehículo.
     */
    public String getPatente() {
        return patente;
    }

    /**
     * Modifica la patente del vehículo.
     * @param patente Nueva patente.
     */
    public void setPatente(String patente) {
        this.patente = patente;
    }

    /**
     * Obtiene la marca del vehículo.
     * @return Marca del vehículo.
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Modifica la marca del vehículo.
     * @param marca Nueva marca.
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Obtiene el modelo del vehículo.
     * @return Modelo del vehículo.
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Modifica el modelo del vehículo.
     * @param modelo Nuevo modelo.
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Obtiene el tipo de vehículo.
     * @return Tipo de vehículo.
     */
    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    /**
     * Modifica el tipo de vehículo.
     * @param tipoVehiculo Nuevo tipo de vehículo.
     */
    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    /**
     * Obtiene la capacidad de pasajeros del vehículo.
     * @return Capacidad de pasajeros.
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Modifica la capacidad de pasajeros del vehículo.
     * @param capacidad Nueva capacidad de pasajeros.
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * Obtiene un resumen de las características del vehículo.
     *
     * @return Información del vehículo registrado.
     */
    @Override
    public String toString() {
        return "- Vehiculo - "
                + "\n Patente: " + patente
                + "\n Marca: " + marca
                + "\n Modelo: " + modelo
                + "\n Tipo de Vehiculo: " + tipoVehiculo
                + "\n Capacidad: " + capacidad + " pasajeros";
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