package ui;

import data.GestorEntidades;
import excepciones.RutInvalidoException;
import model.*;
import utiles.Rut;

import javax.swing.*;
import java.awt.*;

/**
 * Formularios para el registro de entidades
 * del sistema Llanquihue Tour.
 *
 * @author Hxru
 */
public class FormularioRegistro {

    private final GestorEntidades gestor;
    private final JFrame ventana;

    /**
     * Constructor de los formularios de registro.
     *
     * @param gestor Gestor de entidades.
     * @param ventana Ventana principal.
     */
    public FormularioRegistro(GestorEntidades gestor,
                              JFrame ventana) {

        this.gestor = gestor;
        this.ventana = ventana;
    }

    /**
     * Muestra el formulario correspondiente
     * al tipo de entidad seleccionado.
     *
     * @param tipo Tipo de entidad.
     * @return true si se registra correctamente.
     */
    public boolean mostrarFormulario(String tipo) {

        if (tipo.equals("Vehículo")) {
            return registrarVehiculo();
        }

        return registrarPersona(tipo);
    }

    /**
     * Registra clientes, guías y colaboradores.
     */
    private boolean registrarPersona(String tipo) {

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 10, 8));

        JTextField codigo = agregarCampo(panel, "Código:");
        JTextField nombre = agregarCampo(panel, "Nombre:");
        JTextField apellido = agregarCampo(panel, "Apellido:");
        JTextField rut = agregarCampo(panel, "RUT:");
        JTextField calle = agregarCampo(panel, "Calle:");
        JTextField numero = agregarCampo(panel, "Número:");
        JTextField comuna = agregarCampo(panel, "Comuna:");
        JTextField ciudad = agregarCampo(panel, "Ciudad:");

        JCheckBox frecuente = new JCheckBox("Sí");

        JTextField campo1 = new JTextField();
        JTextField campo2 = new JTextField();

        switch (tipo) {

            case "Cliente":

                panel.add(new JLabel("Cliente frecuente:"));
                panel.add(frecuente);
                break;

            case "Guía turístico":

                campo1 = agregarCampo(panel, "Especialidad:");
                campo2 = agregarCampo(panel, "Idioma:");
                break;

            case "Colaborador":

                campo1 = agregarCampo(panel, "Servicio:");
                campo2 = agregarCampo(panel, "Empresa:");
                break;
        }

        while (true) {

            int opcion = Dialogos.showConfirmDialog(
                    ventana,
                    panel,
                    "Registrar " + tipo,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                String codigoPersona = obtenerTexto(codigo);
                String nombrePersona = obtenerTexto(nombre);
                String apellidoPersona = obtenerTexto(apellido);

                Rut rutPersona = obtenerRut(rut);

                Direccion direccion = new Direccion(
                        obtenerTexto(calle),
                        obtenerNumero(numero),
                        obtenerTexto(comuna),
                        obtenerTexto(ciudad));

                Registrable entidad;

                switch (tipo) {

                    case "Cliente":

                        entidad = new Cliente(
                                nombrePersona,
                                apellidoPersona,
                                direccion,
                                rutPersona,
                                codigoPersona,
                                frecuente.isSelected());
                        break;

                    case "Guía turístico":

                        entidad = new GuiaTuristico(
                                nombrePersona,
                                apellidoPersona,
                                direccion,
                                rutPersona,
                                codigoPersona,
                                obtenerTexto(campo1),
                                obtenerTexto(campo2));
                        break;

                    case "Colaborador":

                        entidad = new ColaboradorExterno(
                                nombrePersona,
                                apellidoPersona,
                                direccion,
                                rutPersona,
                                codigoPersona,
                                obtenerTexto(campo1),
                                obtenerTexto(campo2));
                        break;

                    default:

                        throw new IllegalArgumentException(
                                "Tipo de entidad desconocido.");
                }

                gestor.agregarEntidad(entidad);

                mostrarExito();

                return true;

            } catch (RutInvalidoException |
                     IllegalArgumentException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Muestra el formulario de registro de vehículos.
     */
    private boolean registrarVehiculo() {

        JPanel panel = new JPanel(
                new GridLayout(0, 2, 10, 8));

        JTextField patente = agregarCampo(panel, "Patente:");
        JTextField marca = agregarCampo(panel, "Marca:");
        JTextField modelo = agregarCampo(panel, "Modelo:");
        JTextField tipo = agregarCampo(panel, "Tipo de vehículo:");
        JTextField capacidad = agregarCampo(panel, "Capacidad:");

        while (true) {

            int opcion = Dialogos.showConfirmDialog(
                    ventana,
                    panel,
                    "Registrar vehículo",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (opcion != JOptionPane.OK_OPTION) {
                return false;
            }

            try {

                Vehiculo vehiculo = new Vehiculo(
                        obtenerTexto(patente).toUpperCase(),
                        obtenerTexto(marca),
                        obtenerTexto(modelo),
                        obtenerTexto(tipo),
                        obtenerNumero(capacidad));

                gestor.agregarEntidad(vehiculo);

                mostrarExito();

                return true;

            } catch (RutInvalidoException |
                     IllegalArgumentException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Agrega una etiqueta y un campo de texto.
     */
    private JTextField agregarCampo(JPanel panel,
                                    String etiqueta) {

        JTextField campo = new JTextField(20);

        panel.add(new JLabel(etiqueta));
        panel.add(campo);

        return campo;
    }

    /**
     * Valida que un campo no esté vacío.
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
     * Valida y obtiene un número entero positivo.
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
     * Convierte un RUT ingresado en un objeto Rut.
     */
    private Rut obtenerRut(JTextField campo) {

        String texto = obtenerTexto(campo)
                .replace(".", "")
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase();

        if (!texto.matches("[0-9]{7,8}[0-9K]")) {

            throw new RutInvalidoException(
                    "El formato del RUT no es válido.");
        }

        int numero = Integer.parseInt(
                texto.substring(0, texto.length() - 1));

        char dv = texto.charAt(texto.length() - 1);

        Rut rut = new Rut(numero, dv);

        if (!rut.esValido()) {

            throw new RutInvalidoException(
                    "El RUT ingresado no es válido.");
        }

        return rut;
    }

    /**
     * Muestra un mensaje de registro exitoso.
     */
    private void mostrarExito() {

        Dialogos.showMessageDialog(
                ventana,
                "Registro ingresado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Muestra un mensaje de error.
     */
    private void mostrarError(String mensaje) {

        Dialogos.showMessageDialog(
                ventana,
                mensaje,
                "Error de registro",
                JOptionPane.ERROR_MESSAGE);
    }
}