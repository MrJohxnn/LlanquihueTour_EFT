package data;

import java.util.ArrayList;
import model.Registrable;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Vehiculo;
import model.Persona;
import excepciones.RutInvalidoException;
import model.Cliente;

/**
 * Clase encargada de gestionar las entidades de Llanquihue Tour.
 *
 * Utiliza una colección polimórfica de tipo Registrable,
 * permitiendo almacenar diferentes tipos de entidades.
 *
 * Implementa el uso de instanceof para identificar y procesar
 * las características específicas de cada entidad.
 *
 * @author Hxru
 */
public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    /**
     * Constructor de la clase GestorEntidades.
     *
     * Inicializa una colección vacía de entidades registrables.
     */
    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    /**
     * Agrega una nueva entidad a la colección.
     *
     * @param entidad Entidad que se desea registrar.
     */
    /**
     * Valida y agrega una entidad a la colección.
     *
     * @param entidad Entidad que se desea registrar.
     */
    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede estar vacía.");
        }

        if (entidad instanceof Persona) {
            Persona persona = (Persona) entidad;

            if (persona.getRut() == null || !persona.getRut().esValido()) {
                throw new RutInvalidoException("El RUT ingresado no es válido.");
            }

            if (buscarPorRut(persona.getRut().getNumero(),
                    persona.getRut().getdVerificador()) != null) {
                throw new IllegalArgumentException("El RUT ya se encuentra registrado.");
            }

            String codigo = obtenerCodigoPersona(persona);

            if (codigo == null || codigo.isBlank()) {
                throw new IllegalArgumentException("El código no puede estar vacío.");
            }

            for (Registrable registrada : entidades) {
                if (registrada.getClass() == persona.getClass()
                        && codigo.trim().equalsIgnoreCase(
                                obtenerCodigoPersona((Persona) registrada).trim())) {
                    throw new IllegalArgumentException("El código ya se encuentra registrado.");
                }
            }
        }

        if (entidad instanceof Vehiculo) {
            Vehiculo vehiculo = (Vehiculo) entidad;

            if (vehiculo.getPatente() == null || vehiculo.getPatente().isBlank()) {
                throw new IllegalArgumentException("La patente no puede estar vacía.");
            }

            if (buscarPorPatente(vehiculo.getPatente()) != null) {
                throw new IllegalArgumentException("La patente ya se encuentra registrada.");
            }

            if (vehiculo.getCapacidad() <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser mayor a cero.");
            }
        }

        entidades.add(entidad);
    }

    /**
     * Obtiene el código según el tipo de persona.
     * @param persona Persona que se desea consultar.
     * @return Código de la persona.
     */
    private String obtenerCodigoPersona(Persona persona) {
        if (persona instanceof Cliente) {
            return ((Cliente) persona).getCodigoCliente();
        } else if (persona instanceof GuiaTuristico) {
            return ((GuiaTuristico) persona).getCodigoGuia();
        } else if (persona instanceof ColaboradorExterno) {
            return ((ColaboradorExterno) persona).getCodigoColaborador();
        }
        return null;
    }

    /**
     * Busca una persona mediante el número y dígito verificador de su RUT.
     * @param numero Número del RUT.
     * @param dv Dígito verificador.
     * @return Persona encontrada o null.
     */
    public Persona buscarPorRut(int numero, char dv) {
        return buscarPorRut(numero + "-" + dv);
    }

    /**
     * Obtiene la cantidad total de entidades registradas.
     *
     * @return Cantidad de elementos almacenados en la colección.
     */
    public int cantidadEntidades() {
        return entidades.size();
    }

    /**
     * Obtiene un listado de todas las entidades registradas.
     *
     * @return Listado de entidades o mensaje de ausencia de registros.
     */
    public String listarEntidades() {

        if (entidades.isEmpty()) {
            return "No existen entidades registradas.";
        }

        String listado = "";

        for (Registrable entidad : entidades) {
            listado += entidad.mostrarResumen();
            listado += "\n--------------------------\n";
        }

        return listado;
    }

    /**
     * Genera un resumen de las entidades registradas.
     *
     * Utiliza instanceof para identificar los diferentes tipos
     * de entidades y acceder a sus características específicas.
     *
     * Incluye la cantidad de guías turísticos, sus especialidades,
     * los colaboradores externos, sus servicios, los vehículos
     * y la capacidad total de pasajeros.
     *
     * @return Resumen general de las entidades registradas.
     */
    public String resumenEntidades() {

        int totalClientes = 0;
        int totalGuias = 0;
        int totalColaboradores = 0;
        int totalVehiculos = 0;
        int totalCapacidad = 0;

        String especialidades = "";
        String servicios = "";

        for (Registrable entidad : entidades) {

            if (entidad instanceof Cliente) {

                totalClientes++;

            } else if (entidad instanceof GuiaTuristico) {

                totalGuias++;

                GuiaTuristico guia = (GuiaTuristico) entidad;

                especialidades += "\n - " + guia.getEspecialidad();

            } else if (entidad instanceof ColaboradorExterno) {

                totalColaboradores++;

                ColaboradorExterno colaborador =
                        (ColaboradorExterno) entidad;

                servicios += "\n - " + colaborador.getServicio();

            } else if (entidad instanceof Vehiculo) {

                totalVehiculos++;

                Vehiculo vehiculo = (Vehiculo) entidad;

                totalCapacidad += vehiculo.getCapacidad();
            }
        }

        if (especialidades.isEmpty()) {
            especialidades = "\n Sin especialidades registradas.";
        }

        if (servicios.isEmpty()) {
            servicios = "\n Sin servicios registrados.";
        }

        return "Total de entidades: " + cantidadEntidades()
                + "\n\n Clientes: " + totalClientes
                + "\n\n Guias turisticos: " + totalGuias
                + "\n Especialidades:" + especialidades
                + "\n\n Colaboradores externos: " + totalColaboradores
                + "\n Servicios:" + servicios
                + "\n\n Vehiculos: " + totalVehiculos
                + "\n Capacidad total: " + totalCapacidad + " pasajeros";
    }

    /**
     * Busca una persona mediante su RUT.
     *
     * @param rutBuscado RUT que se desea encontrar.
     * @return Persona encontrada o null.
     */
    public Persona buscarPorRut(String rutBuscado) {

        if (rutBuscado == null) {
            return null;
        }

        String rutNormalizado = rutBuscado
                .replace(".", "")
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase();

        for (Registrable entidad : entidades) {

            if (entidad instanceof Persona) {

                Persona persona = (Persona) entidad;

                String rutRegistrado = persona.getRut()
                        .toString()
                        .replace(".", "")
                        .replace("-", "")
                        .replace(" ", "")
                        .toUpperCase();

                if (rutRegistrado.equals(rutNormalizado)) {
                    return persona;
                }
            }
        }

        return null;
    }

    /**
     * Busca un vehículo mediante su patente.
     *
     * @param patente Patente que se desea encontrar.
     * @return Vehículo encontrado o null.
     */
    public Vehiculo buscarPorPatente(String patente) {

        if (patente == null) {
            return null;
        }

        for (Registrable entidad : entidades) {

            if (entidad instanceof Vehiculo) {

                Vehiculo vehiculo = (Vehiculo) entidad;

                if (patente.trim().equalsIgnoreCase(
                        vehiculo.getPatente().trim())) {

                    return vehiculo;
                }
            }
        }

        return null;
    }

    /**
     * Obtiene una copia de las entidades registradas.
     *
     * @return Colección de entidades.
     */
    public ArrayList<Registrable> getEntidades() {
        return new ArrayList<>(entidades);
    }

    /**
     * Obtiene los clientes registrados en el sistema.
     *
     * @return Colección de clientes.
     */
    public ArrayList<Cliente> getClientes() {

        ArrayList<Cliente> clientes = new ArrayList<>();

        for (Registrable entidad : entidades) {

            if (entidad instanceof Cliente) {
                clientes.add((Cliente) entidad);
            }
        }

        return clientes;
    }

    /**
     * Obtiene los guías turísticos registrados.
     *
     * @return Colección de guías turísticos.
     */
    public ArrayList<GuiaTuristico> getGuiasTuristicos() {

        ArrayList<GuiaTuristico> guias = new ArrayList<>();

        for (Registrable entidad : entidades) {

            if (entidad instanceof GuiaTuristico) {
                guias.add((GuiaTuristico) entidad);
            }
        }

        return guias;
    }
}