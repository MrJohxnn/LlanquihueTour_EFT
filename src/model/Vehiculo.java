package model;

public class Vehiculo implements Registrable{
    private String patente;
    private String marca;
    private String modelo;
    private String tipoVehiculo;
    private int capacidad;

    public Vehiculo(String patente, String marca, String modelo, String tipoVehiculo, int capacidad) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.tipoVehiculo = tipoVehiculo;
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "- Vehiculo - " + "\n Patente: " + patente + "\n Marca: " + marca + "\n Modelo: " + modelo + "\n Tipo de Vehiculo: " + tipoVehiculo + "\n Capacidad: " + capacidad + " pasajeros";
    }
}
