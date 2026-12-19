package model;

import utiles.Rut;

/**
 * Clase que representa a un colaborador externo de Llanquihue Tour.
 *
 * Hereda los datos personales de la clase Persona e incorpora
 * información sobre su código, servicio y empresa.
 *
 * @author Hxru
 */
public class ColaboradorExterno extends Persona {

    private String codigoColaborador;
    private String servicio;
    private String empresa;

    /**
     * Constructor de la clase ColaboradorExterno.
     *
     * @param nombre Nombre del colaborador.
     * @param apellido Apellido del colaborador.
     * @param direccion Dirección del colaborador.
     * @param rut RUT del colaborador.
     * @param codigoColaborador Código identificador del colaborador.
     * @param servicio Servicio que ofrece.
     * @param empresa Empresa a la que pertenece.
     */
    public ColaboradorExterno(String nombre,
                              String apellido,
                              Direccion direccion,
                              Rut rut,
                              String codigoColaborador,
                              String servicio,
                              String empresa) {

        super(nombre, apellido, direccion, rut);

        this.codigoColaborador = codigoColaborador;
        this.servicio = servicio;
        this.empresa = empresa;
    }

    /**
     * Obtiene el código del colaborador.
     * @return Código del colaborador.
     */
    public String getCodigoColaborador() {
        return codigoColaborador;
    }

    /**
     * Modifica el código del colaborador.
     * @param codigoColaborador Nuevo código del colaborador.
     */
    public void setCodigoColaborador(String codigoColaborador) {
        this.codigoColaborador = codigoColaborador;
    }

    /**
     * Obtiene el servicio que ofrece el colaborador.
     * @return Servicio del colaborador.
     */
    public String getServicio() {
        return servicio;
    }

    /**
     * Modifica el servicio del colaborador.
     * @param servicio Nuevo servicio.
     */
    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    /**
     * Obtiene la empresa del colaborador.
     * @return Nombre de la empresa.
     */
    public String getEmpresa() {
        return empresa;
    }

    /**
     * Modifica la empresa del colaborador.
     * @param empresa Nuevo nombre de la empresa.
     */
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /**
     * Obtiene un resumen de los datos personales
     * y específicos del colaborador externo.
     *
     * @return Información del colaborador externo registrado.
     */
    @Override
    public String toString() {
        return "- Colaborador Externo - \n"
                + super.toString()
                + "\n Codigo Colaborador: " + codigoColaborador
                + "\n Servicio: " + servicio
                + "\n Empresa: " + empresa;
    }
    /**
     * Obtiene el resumen de la entidad.
     * @return Información de la entidad.
     */
    @Override
    public String mostrarResumen() {
        return toString();
    }
}