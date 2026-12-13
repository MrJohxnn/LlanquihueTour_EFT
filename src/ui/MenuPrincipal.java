package ui;

import data.GestorEntidades;
import model.Vehiculo;
import model.GuiaTuristico;
import model.Direccion;
import utiles.Rut;
import model.ColaboradorExterno;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

import javax.swing.*;

public class MenuPrincipal {
    private GestorEntidades gestor;

    public MenuPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;
    }

    public void mostrarMenu() {
        String[] opciones = {
                "Registrar guia turistico",
                "Registrar colaborador externo",
                "Registrar vehiculo",
                "Listar entidades",
                "Resumen de entidades",
                "Salir"
        };

        String opcion;
        do {
            opcion = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción",
                    "Llanquihue Tour",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "Registrar guia turistico": registrarGuiaTuristico(); break;
                case "Registrar colaborador externo": registrarColaboradorExterno(); break;
                case "Registrar vehiculo": registrarVehiculo(); break;
                case "Listar entidades": mostrarInformacion("Listado de entidades", gestor.listarEntidades()); break;
                case "Resumen de entidades": mostrarInformacion("Resumen de entidades", gestor.resumenEntidades()); break;
                case "Salir": break;
            }
        }
        while (!opcion.equals("Salir"));
    }

    private void registrarVehiculo() {

        String patente = solicitarTexto("Ingrese la patente:");

        if (patente == null) {
            return;
        }

        String marca = solicitarTexto("Ingrese la marca:");

        if (marca == null) {
            return;
        }

        String modelo = solicitarTexto("Ingrese el modelo:");

        if (modelo == null) {
            return;
        }

        String tipoVehiculo = solicitarTexto("Ingrese el tipo de vehiculo:");

        if (tipoVehiculo == null) {
            return;
        }

        Integer capacidad = solicitarNumero(
                "Ingrese la capacidad de pasajeros:");

        if (capacidad == null) {
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                patente, marca, modelo,
                tipoVehiculo, capacidad);

        gestor.agregarEntidad(vehiculo);

        JOptionPane.showMessageDialog(null,
                "Vehiculo registrado correctamente.");
    }

    private String solicitarTexto(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, mensaje);

            if (texto == null) {
                return null;
            }

            if (texto.isBlank()) {
                JOptionPane.showMessageDialog(
                        null,
                        "El campo no puede estar vacío.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                return texto.trim();
            }
        }
    }

    private Integer solicitarNumero(String mensaje) {
        while (true) {
            String texto = solicitarTexto(mensaje);

            if (texto == null) {
                return null;
            }

            try {
                int numero = Integer.parseInt(texto);

                if (numero > 0) {
                    return numero;
                }

                JOptionPane.showMessageDialog(
                        null,
                        "El numero debe ser mayor a cero.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar un numero entero.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private Direccion solicitarDireccion() {
        String calle = solicitarTexto("Ingresa la calle:");

        if (calle == null) {
            return null;
        }

        Integer numero = solicitarNumero("Ingrese el numero de residencia");

        if (numero == null) {
            return null;
        }

        String comuna = solicitarTexto("Ingrese la comuna");

        if (comuna == null) {
            return null;
        }

        String ciudad = solicitarTexto("Ingrese la ciudad:");

        if (ciudad == null) {
            return null;
        }

        return new Direccion(calle, numero, comuna, ciudad);
    }

    private Rut solicitarRut() {

        while (true) {
            Integer numero = solicitarNumero("Ingrese el RUT sin puntos ni digito verificador:");

            if (numero == null) {
                return null;
            }

            String dv = solicitarTexto("Ingrese el digito verificador:");

            if (dv == null) {
                return null;
            }

            if (dv.length() == 1) {
                Rut rut = new Rut(numero, Character.toUpperCase(dv.charAt(0)));

                if (rut.esValido()) {
                    return rut;
                }
            }

            JOptionPane.showMessageDialog(
                    null,
                    "El RUT ingresado no es valido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarGuiaTuristico() {
        String nombre = solicitarTexto("Ingrese el nombre:");

        if (nombre == null) {
            return;
        }

        String apellido = solicitarTexto("Ingrese el apellido:");

        if (apellido == null) {
            return;
        }

        Rut rut = solicitarRut();

        if (rut == null) {
            return;
        }

        Direccion direccion = solicitarDireccion();

        if (direccion == null) {
            return;
        }

        String codigoGuia = solicitarTexto("Ingrese el codigo del guia:");

        if (codigoGuia == null) {
            return;
        }

        String especialidad = solicitarTexto("Ingrese la especialidad:");

        if (especialidad == null) {
            return;
        }

        String idioma = solicitarTexto("Ingrese el idioma:");

        if (idioma == null) {
            return;
        }

        GuiaTuristico guia = new GuiaTuristico(
                nombre,
                apellido,
                direccion,
                rut,
                codigoGuia,
                especialidad,
                idioma);

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(
                null,
                "Guia turistico registrado correctamente.");
    }

    private void registrarColaboradorExterno() {
        String nombre = solicitarTexto("Ingrese el nombre:");

        if (nombre == null) {
            return;
        }

        String apellido = solicitarTexto("Ingrese el apellido:");

        if (apellido == null) {
            return;
        }
        Rut rut = solicitarRut();

        if (rut == null) {
            return;
        }

        Direccion direccion = solicitarDireccion();

        if (direccion == null) {
            return;
        }

        String codigoColaborador = solicitarTexto("Ingrese el codigo del colaborador:");

        if (codigoColaborador == null) {
            return;
        }

        String servicio = solicitarTexto("Ingrese el servicio que ofrece:");

        if (servicio == null) {
            return;
        }

        String empresa = solicitarTexto("Ingrese el nombre de la empresa:");

        if (empresa == null) {
            return;
        }

        ColaboradorExterno colaborador = new ColaboradorExterno(
                nombre, apellido, direccion, rut, codigoColaborador, servicio, empresa);

        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(
                null,
                "Colaborador externo registrado correctamente.");
    }

    private void mostrarInformacion(String titulo, String contenido) {
        JTextArea areaTexto = new JTextArea(contenido, 20, 45);

        areaTexto.setEditable(false);
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        areaTexto.setCaretPosition(0);

        JScrollPane scroll = new JScrollPane(areaTexto);

        JOptionPane.showMessageDialog(
                null,
                scroll,
                titulo,
                JOptionPane.INFORMATION_MESSAGE);
    }
}
