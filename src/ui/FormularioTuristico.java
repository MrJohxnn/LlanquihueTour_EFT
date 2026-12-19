package ui;

import data.GestorEntidades;
import service.GestionTuristica;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Itinerario;
import model.Cliente;
import model.Reserva;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Formularios para administrar las operaciones
 * turísticas de Llanquihue Tour.
 *
 * @author Hxru
 */
public class FormularioTuristico {

    private final GestorEntidades gestor;
    private final GestionTuristica gestionTuristica;
    private final JFrame ventana;

    /**
     * Constructor de los formularios turísticos.
     *
     * @param gestor Gestor de entidades.
     * @param gestionTuristica Gestor turístico.
     * @param ventana Ventana principal.
     */
    public FormularioTuristico(
            GestorEntidades gestor,
            GestionTuristica gestionTuristica,
            JFrame ventana) {

        this.gestor = gestor;
        this.gestionTuristica = gestionTuristica;
        this.ventana = ventana;
    }

    /**
     * Permite registrar un paquete turístico.
     *
     * @return true si el paquete fue registrado.
     */
    public boolean registrarPaquete() {

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 10, 8));

        JTextField codigo = agregarCampo(panel, "Código:");
        JTextField nombre = agregarCampo(panel, "Nombre:");
        JTextField precio = agregarCampo(panel, "Precio ($):");
        JTextField cupos = agregarCampo(panel, "Cupos totales:");

        while (true) {

            int opcion = Dialogos.showConfirmDialog(
                    ventana,
                    panel,
                    "Nuevo paquete turístico",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                PaqueteTuristico paquete =
                        new PaqueteTuristico(
                                obtenerTexto(codigo).toUpperCase(),
                                obtenerTexto(nombre),
                                obtenerNumero(precio),
                                obtenerNumero(cupos));

                gestionTuristica.agregarPaquete(paquete);

                mostrarExito(
                        "Paquete registrado correctamente.");

                return true;

            } catch (IllegalArgumentException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Agrega una actividad al itinerario de un paquete.
     *
     * @param codigoPaquete Código del paquete seleccionado.
     * @return true si la actividad fue registrada.
     */
    public boolean registrarItinerario(String codigoPaquete) {

        ArrayList<GuiaTuristico> guias =
                gestor.getGuiasTuristicos();

        if (guias.isEmpty()) {

            mostrarError(
                    "Debes registrar al menos un guía turístico.");

            return false;
        }

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 10, 8));

        JTextField actividad =
                agregarCampo(panel, "Actividad:");

        JTextField horaInicio =
                agregarCampo(panel, "Hora inicio (HH:mm):");

        JTextField horaTermino =
                agregarCampo(panel, "Hora término (HH:mm):");

        JComboBox<String> comboGuias = new JComboBox<>();

        for (GuiaTuristico guia : guias) {

            comboGuias.addItem(
                    guia.getCodigoGuia() + " - "
                            + guia.getNombre() + " "
                            + guia.getApellido());
        }

        panel.add(new JLabel("Guía responsable:"));
        panel.add(comboGuias);

        while (true) {

            int opcion = Dialogos.showConfirmDialog(
                    ventana,
                    panel,
                    "Agregar actividad - " + codigoPaquete,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                LocalTime inicio = LocalTime.parse(
                        obtenerTexto(horaInicio));

                LocalTime termino = LocalTime.parse(
                        obtenerTexto(horaTermino));

                GuiaTuristico guia =
                        guias.get(comboGuias.getSelectedIndex());

                Itinerario itinerario = new Itinerario(
                        obtenerTexto(actividad),
                        inicio,
                        termino,
                        guia);

                gestionTuristica.agregarItinerario(
                        codigoPaquete, itinerario);

                mostrarExito(
                        "Actividad agregada correctamente.");

                return true;

            } catch (DateTimeParseException e) {

                mostrarError(
                        "Ingresa las horas en formato HH:mm.");

            } catch (IllegalArgumentException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Muestra las actividades de un paquete turístico.
     *
     * @param codigoPaquete Código del paquete.
     */
    public void mostrarItinerario(String codigoPaquete) {

        PaqueteTuristico paquete =
                gestionTuristica.buscarPaquete(codigoPaquete);

        if (paquete == null) {

            mostrarError("El paquete no existe.");
            return;
        }

        StringBuilder texto = new StringBuilder();

        texto.append("Paquete: ")
                .append(paquete.getNombre())
                .append("\n\n");

        if (paquete.getItinerarios().isEmpty()) {

            texto.append("No existen actividades registradas.");

        } else {

            for (Itinerario itinerario :
                    paquete.getItinerarios()) {

                texto.append(itinerario)
                        .append("\n\n");
            }
        }

        JTextArea area = new JTextArea(
                texto.toString(), 12, 50);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        area.setCaretPosition(0);

        Dialogos.showMessageDialog(
                ventana,
                new JScrollPane(area),
                "Itinerario turístico",
                JOptionPane.INFORMATION_MESSAGE);
    }
    /**
     * Permite registrar una reserva turística.
     *
     * @return true si la reserva fue registrada.
     */
    public boolean registrarReserva() {

        ArrayList<Cliente> clientes = gestor.getClientes();

        ArrayList<PaqueteTuristico> paquetes =
                gestionTuristica.paquetesDisponibles();

        if (clientes.isEmpty()) {

            mostrarError("No existen clientes registrados.");
            return false;
        }

        if (paquetes.isEmpty()) {

            mostrarError("No existen paquetes con cupos disponibles.");
            return false;
        }

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 10, 8));

        JTextField codigo = agregarCampo(panel, "Código:");

        JComboBox<String> comboClientes = new JComboBox<>();

        for (Cliente cliente : clientes) {

            comboClientes.addItem(
                    cliente.getCodigoCliente() + " - "
                            + cliente.getNombre() + " "
                            + cliente.getApellido());
        }

        panel.add(new JLabel("Cliente:"));
        panel.add(comboClientes);

        JComboBox<String> comboPaquetes = new JComboBox<>();

        for (PaqueteTuristico paquete : paquetes) {

            comboPaquetes.addItem(
                    paquete.getCodigo() + " - "
                            + paquete.getNombre());
        }

        panel.add(new JLabel("Paquete turístico:"));
        panel.add(comboPaquetes);

        JLabel lblPrecio = new JLabel();
        JLabel lblDisponibles = new JLabel();
        JLabel lblTotal = new JLabel();

        panel.add(new JLabel("Precio por pasajero:"));
        panel.add(lblPrecio);

        panel.add(new JLabel("Cupos disponibles:"));
        panel.add(lblDisponibles);

        JSpinner pasajeros = new JSpinner(
                new SpinnerNumberModel(
                        1, 1,
                        paquetes.get(0).getCuposDisponibles(), 1));

        panel.add(new JLabel("Cantidad de pasajeros:"));
        panel.add(pasajeros);

        lblTotal.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        panel.add(new JLabel("Total de la reserva:"));
        panel.add(lblTotal);

        Runnable actualizarTotal = () -> {

            PaqueteTuristico paquete =
                    paquetes.get(comboPaquetes.getSelectedIndex());

            int cantidad = (Integer) pasajeros.getValue();

            long total = (long) paquete.getPrecio() * cantidad;

            lblTotal.setText(String.format(java.util.Locale.forLanguageTag("es-CL"), "$%,d", total));
        };

        Runnable actualizarPaquete = () -> {

            PaqueteTuristico paquete =
                    paquetes.get(comboPaquetes.getSelectedIndex());

            lblPrecio.setText(
                    String.format(java.util.Locale.forLanguageTag("es-CL"), "$%,d", paquete.getPrecio()));

            lblDisponibles.setText(
                    String.valueOf(paquete.getCuposDisponibles()));

            pasajeros.setModel(
                    new SpinnerNumberModel(
                            1, 1,
                            paquete.getCuposDisponibles(), 1));

            actualizarTotal.run();
        };

        comboPaquetes.addActionListener(
                e -> actualizarPaquete.run());

        pasajeros.addChangeListener(
                e -> actualizarTotal.run());

        actualizarPaquete.run();

        while (true) {

            int opcion = Dialogos.showConfirmDialog(
                    ventana,
                    panel,
                    "Nueva reserva turística",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                pasajeros.commitEdit();

                Cliente cliente =
                        clientes.get(comboClientes.getSelectedIndex());

                PaqueteTuristico paquete =
                        paquetes.get(comboPaquetes.getSelectedIndex());

                int cantidad = (Integer) pasajeros.getValue();

                Reserva reserva =
                        gestionTuristica.registrarReserva(
                                obtenerTexto(codigo).toUpperCase(),
                                cliente,
                                paquete.getCodigo(),
                                cantidad);

                mostrarExito(
                        "Reserva registrada correctamente."
                                + "\nTotal: "
                                + String.format(java.util.Locale.forLanguageTag("es-CL"), "$%,d", reserva.getTotal()));

                return true;

            } catch (java.text.ParseException e) {

                mostrarError("Cantidad de pasajeros inválida.");

            } catch (IllegalArgumentException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Cancela una reserva y libera sus cupos.
     *
     * @param codigo Código de la reserva.
     * @return true si la reserva fue cancelada.
     */
    public boolean cancelarReserva(String codigo) {

        Reserva reserva =
                gestionTuristica.buscarReserva(codigo);

        if (reserva == null) {

            mostrarError("La reserva no existe.");
            return false;
        }

        if (!reserva.isActiva()) {

            mostrarError("La reserva ya está cancelada.");
            return false;
        }

        int opcion = Dialogos.showConfirmDialog(
                ventana,
                "¿Deseas cancelar la reserva " + codigo + "?"
                        + "\nSe liberarán "
                        + reserva.getCantidadPasajeros()
                        + " cupos.",
                "Cancelar reserva",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (opcion != JOptionPane.YES_OPTION) {
            return false;
        }

        try {

            gestionTuristica.cancelarReserva(codigo);

            mostrarExito(
                    "Reserva cancelada correctamente."
                            + "\nLos cupos han sido liberados.");

            return true;

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            mostrarError(e.getMessage());

            return false;
        }
    }

    /**
     * Agrega un campo de texto al formulario.
     */
    private JTextField agregarCampo(
            JPanel panel, String etiqueta) {

        JTextField campo = new JTextField(20);

        panel.add(new JLabel(etiqueta));
        panel.add(campo);

        return campo;
    }

    /**
     * Obtiene y valida un campo de texto.
     */
    private String obtenerTexto(JTextField campo) {

        String texto = campo.getText().trim();

        if (texto.isEmpty()) {

            throw new IllegalArgumentException(
                    "Debes completar todos los campos.");
        }

        return texto;
    }

    /**
     * Obtiene y valida un número entero positivo.
     */
    private int obtenerNumero(JTextField campo) {

        int numero;

        try {

            numero = Integer.parseInt(obtenerTexto(campo));

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Debes ingresar un número entero válido.");
        }

        if (numero <= 0) {

            throw new IllegalArgumentException(
                    "El número debe ser mayor que cero.");
        }

        return numero;
    }

    /**
     * Muestra un mensaje de confirmación.
     */
    private void mostrarExito(String mensaje) {

        Dialogos.showMessageDialog(
                ventana,
                mensaje,
                "Operación exitosa",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Muestra un mensaje de error.
     */
    private void mostrarError(String mensaje) {

        Dialogos.showMessageDialog(
                ventana,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}