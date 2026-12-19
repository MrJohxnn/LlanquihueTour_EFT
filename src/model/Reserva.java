package model;

import java.time.LocalDate;

/**
 * Clase que representa una reserva turística.
 *
 * Relaciona un cliente con un paquete turístico,
 * administrando los pasajeros, el precio y el estado.
 *
 * @author Hxru
 */
public class Reserva {

    private String codigo;
    private Cliente cliente;
    private PaqueteTuristico paquete;
    private int cantidadPasajeros;
    private LocalDate fechaReserva;
    private long total;
    private boolean activa;

    /**
     * Constructor de la clase Reserva.
     *
     * @param codigo Código identificador de la reserva.
     * @param cliente Cliente que realiza la reserva.
     * @param paquete Paquete turístico seleccionado.
     * @param cantidadPasajeros Cantidad de pasajeros.
     */
    public Reserva(String codigo, Cliente cliente,
                   PaqueteTuristico paquete,
                   int cantidadPasajeros) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El código no puede estar vacío.");
        }

        if (cliente == null || paquete == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente y un paquete.");
        }

        if (!paquete.tieneDisponibilidad(cantidadPasajeros)) {
            throw new IllegalArgumentException(
                    "Cantidad inválida o cupos insuficientes.");
        }

        this.codigo = codigo;
        this.cliente = cliente;
        this.paquete = paquete;
        this.cantidadPasajeros = cantidadPasajeros;
        this.fechaReserva = LocalDate.now();
        this.total = (long) paquete.getPrecio() * cantidadPasajeros;

        paquete.reservarCupos(cantidadPasajeros);

        this.activa = true;
    }

    /**
     * Obtiene el código identificador.
     * @return El código identificador.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el cliente asociado.
     * @return El cliente asociado.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Obtiene el paquete turístico reservado.
     * @return El paquete turístico reservado.
     */
    public PaqueteTuristico getPaquete() {
        return paquete;
    }

    /**
     * Obtiene la cantidad de pasajeros.
     * @return La cantidad de pasajeros.
     */
    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }

    /**
     * Obtiene la fecha de creación de la reserva.
     * @return La fecha de creación de la reserva.
     */
    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    /**
     * Obtiene el total calculado al registrar la reserva, en pesos chilenos.
     * @return El total calculado al registrar la reserva, en pesos chilenos.
     */
    public long getTotal() {
        return total;
    }

    /**
     * Indica si la reserva continúa activa.
     * @return true si está activa; false si está cancelada.
     */
    public boolean isActiva() {
        return activa;
    }

    /**
     * Obtiene el estado actual de la reserva.
     *
     * @return Estado de la reserva.
     */
    public String getEstado() {

        return activa ? "Activa" : "Cancelada";
    }

    /**
     * Cancela la reserva y libera los cupos asociados.
     */
    public void cancelarReserva() {

        if (!activa) {
            throw new IllegalArgumentException(
                    "La reserva ya se encuentra cancelada.");
        }

        paquete.liberarCupos(cantidadPasajeros);

        activa = false;
    }

    /**
     * Obtiene la información general de la reserva.
     *
     * @return Descripción de la reserva.
     */
    @Override
    public String toString() {

        return "Reserva: " + codigo
                + "\nCliente: " + cliente.getNombre()
                + " " + cliente.getApellido()
                + "\nPaquete: " + paquete.getNombre()
                + "\nPasajeros: " + cantidadPasajeros
                + "\nFecha: " + fechaReserva
                + "\nTotal: $" + total
                + "\nEstado: " + getEstado();
    }
}