package data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import model.Cliente;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Direccion;
import utiles.Rut;
import excepciones.RutInvalidoException;

/**
 * Clase encargada de cargar personas desde un archivo TXT.
 *
 * Incorpora clientes, guías turísticos y colaboradores
 * externos al gestor de entidades.
 *
 * @author Hxru
 */
public class CargarPersonas {

    /** Inicializa el lector de registros de personas. */
    public CargarPersonas() {
    }

    /**
     * Lee los registros del archivo y crea sus respectivos objetos.
     *
     * @param ruta Ubicación del archivo TXT.
     * @param gestor Gestor de entidades de la aplicación.
     */
    public void cargarArchivo(String ruta, GestorEntidades gestor) {

        int cargados = 0;
        int rechazados = 0;

        try (BufferedReader lector = new BufferedReader(
                new FileReader(ruta, StandardCharsets.UTF_8))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (linea.isBlank()) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                try {

                    String tipo = datos[0];
                    String nombre = datos[1];
                    String apellido = datos[2];

                    int numeroRut = Integer.parseInt(datos[3]);
                    char dv = datos[4].charAt(0);

                    Rut rut = new Rut(numeroRut, dv);

                    Direccion direccion = new Direccion(
                            datos[5],
                            Integer.parseInt(datos[6]),
                            datos[7],
                            datos[8]);

                    if (tipo.equalsIgnoreCase("CLIENTE")) {

                        Cliente cliente = new Cliente(
                                nombre,
                                apellido,
                                direccion,
                                rut,
                                datos[9],
                                Boolean.parseBoolean(datos[10]));

                        gestor.agregarEntidad(cliente);

                    } else if (tipo.equalsIgnoreCase("GUIA")) {

                        GuiaTuristico guia = new GuiaTuristico(
                                nombre,
                                apellido,
                                direccion,
                                rut,
                                datos[9],
                                datos[10],
                                datos[11]);

                        gestor.agregarEntidad(guia);

                    } else if (tipo.equalsIgnoreCase("COLABORADOR")) {

                        ColaboradorExterno colaborador =
                                new ColaboradorExterno(
                                        nombre,
                                        apellido,
                                        direccion,
                                        rut,
                                        datos[9],
                                        datos[10],
                                        datos[11]);

                        gestor.agregarEntidad(colaborador);

                    } else {

                        throw new IllegalArgumentException(
                                "Tipo de persona desconocido.");
                    }

                    cargados++;

                } catch (RutInvalidoException |
                         IllegalArgumentException |
                         IndexOutOfBoundsException e) {

                    rechazados++;

                    System.out.println(
                            "Error en registro: " + linea);

                    System.out.println(
                            "Detalle: " + e.getMessage());
                }
            }

            System.out.println("Registros cargados: " + cargados);
            System.out.println("Registros rechazados: " + rechazados);

        } catch (IOException e) {

            System.out.println(
                    "Error al leer el archivo: " + e.getMessage());
        }
    }
}