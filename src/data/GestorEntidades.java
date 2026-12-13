package data;

import java.util.ArrayList;
import model.Registrable;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Vehiculo;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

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

    public int cantidadEntidades() {
        return entidades.size();
    }

    public String resumenEntidades() {
        int totalGuias = 0;
        int totalColaboradores = 0;
        int totalVehiculos = 0;
        int totalCapacidad = 0;

        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico) {
                totalGuias++;
            }

            else if (entidad instanceof ColaboradorExterno) {
                totalColaboradores++;
            }

            else if (entidad instanceof Vehiculo) {
                totalVehiculos++;

                Vehiculo vehiculo = (Vehiculo) entidad;
                totalCapacidad += vehiculo.getCapacidad();
            }
        }

        return "Total de entidades: " + cantidadEntidades() + "\n Guias turisticos: " + totalGuias + "\n Colaboradores externos: " + totalColaboradores + "\n Vehiculos: " + totalVehiculos + "\n Capacidad total: " + totalCapacidad + " pasajeros";
    }
}