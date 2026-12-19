package service;

import java.util.ArrayList;
import model.Cliente;
import model.Itinerario;
import model.PaqueteTuristico;
import model.Reserva;

/**
 * Clase encargada de administrar los paquetes turísticos
 * y las reservas de Llanquihue Tour.
 *
 * @author Hxru
 */
public class GestionTuristica {

    private ArrayList<PaqueteTuristico> paquetes;
    private ArrayList<Reserva> reservas;

    /**
     * Inicializa las colecciones de gestión turística.
     */
    public GestionTuristica() {
        paquetes = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    /**
     * Registra un nuevo paquete turístico.
     *
     * @param paquete Paquete que se desea registrar.
     */
    public void agregarPaquete(PaqueteTuristico paquete) {

        if (paquete == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar un paquete turístico.");
        }

        if (paquete.getCodigo() == null
                || paquete.getCodigo().isBlank()) {
            throw new IllegalArgumentException(
                    "El código no puede estar vacío.");
        }

        if (paquete.getNombre() == null
                || paquete.getNombre().isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }

        if (buscarPaquete(paquete.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "El código del paquete ya existe.");
        }

        paquetes.add(paquete);
    }

    /**
     * Busca un paquete mediante su código.
     *
     * @param codigo Código del paquete.
     * @return Paquete encontrado o null.
     */
    public PaqueteTuristico buscarPaquete(String codigo) {

        if (codigo == null) {
            return null;
        }

        for (PaqueteTuristico paquete : paquetes) {

            if (codigo.trim().equalsIgnoreCase(
                    paquete.getCodigo().trim())) {

                return paquete;
            }
        }

        return null;
    }

    /**
     * Obtiene los paquetes registrados.
     *
     * @return Copia de la colección de paquetes.
     */
    public ArrayList<PaqueteTuristico> getPaquetes() {
        return new ArrayList<>(paquetes);
    }

    /**
     * Filtra los paquetes que poseen cupos disponibles.
     *
     * @return Paquetes disponibles.
     */
    public ArrayList<PaqueteTuristico> paquetesDisponibles() {

        ArrayList<PaqueteTuristico> disponibles =
                new ArrayList<>();

        for (PaqueteTuristico paquete : paquetes) {

            if (paquete.getCuposDisponibles() > 0) {
                disponibles.add(paquete);
            }
        }

        return disponibles;
    }

    /**
     * Agrega una actividad a un paquete existente.
     *
     * @param codigo Código del paquete.
     * @param itinerario Actividad que se desea agregar.
     */
    public void agregarItinerario(String codigo,
                                  Itinerario itinerario) {

        PaqueteTuristico paquete = buscarPaquete(codigo);

        if (paquete == null) {
            throw new IllegalArgumentException(
                    "El paquete turístico no existe.");
        }

        paquete.agregarItinerario(itinerario);
    }

    /**
     * Registra una reserva turística.
     *
     * @param codigo Código de la reserva.
     * @param cliente Cliente responsable.
     * @param codigoPaquete Código del paquete seleccionado.
     * @param cantidad Cantidad de pasajeros.
     * @return Reserva registrada.
     */
    public Reserva registrarReserva(String codigo,
                                    Cliente cliente,
                                    String codigoPaquete,
                                    int cantidad) {

        if (buscarReserva(codigo) != null) {
            throw new IllegalArgumentException(
                    "El código de la reserva ya existe.");
        }

        PaqueteTuristico paquete =
                buscarPaquete(codigoPaquete);

        if (paquete == null) {
            throw new IllegalArgumentException(
                    "El paquete turístico no existe.");
        }

        Reserva reserva = new Reserva(
                codigo, cliente, paquete, cantidad);

        reservas.add(reserva);

        return reserva;
    }

    /**
     * Busca una reserva mediante su código.
     *
     * @param codigo Código de la reserva.
     * @return Reserva encontrada o null.
     */
    public Reserva buscarReserva(String codigo) {

        if (codigo == null) {
            return null;
        }

        for (Reserva reserva : reservas) {

            if (codigo.trim().equalsIgnoreCase(
                    reserva.getCodigo().trim())) {

                return reserva;
            }
        }

        return null;
    }

    /**
     * Cancela una reserva existente.
     *
     * @param codigo Código de la reserva.
     */
    public void cancelarReserva(String codigo) {

        Reserva reserva = buscarReserva(codigo);

        if (reserva == null) {
            throw new IllegalArgumentException(
                    "La reserva no existe.");
        }

        reserva.cancelarReserva();
    }

    /**
     * Obtiene todas las reservas registradas.
     *
     * @return Copia de la colección de reservas.
     */
    public ArrayList<Reserva> getReservas() {
        return new ArrayList<>(reservas);
    }

    /**
     * Filtra las reservas que se encuentran activas.
     *
     * @return Colección de reservas activas.
     */
    public ArrayList<Reserva> reservasActivas() {

        ArrayList<Reserva> activas = new ArrayList<>();

        for (Reserva reserva : reservas) {

            if (reserva.isActiva()) {
                activas.add(reserva);
            }
        }

        return activas;
    }

    /**
     * Obtiene la cantidad de paquetes y reservas.
     *
     * @return Resumen de la gestión turística.
     */
    @Override
    public String toString() {

        return "Paquetes registrados: " + paquetes.size()
                + "\nPaquetes disponibles: "
                + paquetesDisponibles().size()
                + "\nReservas registradas: " + reservas.size()
                + "\nReservas activas: "
                + reservasActivas().size();
    }
}