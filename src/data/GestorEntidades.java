package data;

import java.util.ArrayList;
import model.Registrable;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Vehiculo;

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
    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    /**
     * Obtiene un listado de todas las entidades registradas.
     *
     * Utiliza el método mostrarResumen de la interfaz Registrable
     * para obtener la información de cada entidad.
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
     * Obtiene la cantidad total de entidades registradas.
     *
     * @return Cantidad de elementos almacenados en la colección.
     */
    public int cantidadEntidades() {
        return entidades.size();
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

        int totalGuias = 0;
        int totalColaboradores = 0;
        int totalVehiculos = 0;
        int totalCapacidad = 0;

        String especialidades = "";
        String servicios = "";

        for (Registrable entidad : entidades) {

            if (entidad instanceof GuiaTuristico) {

                totalGuias++;
                GuiaTuristico guia = (GuiaTuristico) entidad;
                especialidades += "\n - " + guia.getEspecialidad();

            } else if (entidad instanceof ColaboradorExterno) {

                totalColaboradores++;
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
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
                + "\n\n Guias turisticos: " + totalGuias
                + "\n Especialidades:" + especialidades
                + "\n\n Colaboradores externos: " + totalColaboradores
                + "\n Servicios:" + servicios
                + "\n\n Vehiculos: " + totalVehiculos
                + "\n Capacidad total: " + totalCapacidad + " pasajeros";
    }
}