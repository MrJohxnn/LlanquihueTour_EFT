package model;

import utiles.Rut;

public class ColaboradorExterno extends Persona {
    private String codigoColaborador;
    private String servicio;
    private String empresa;

    public ColaboradorExterno(String nombre, String apellido, Direccion direccion, Rut rut, String codigoColaborador, String servicio, String empresa) {
        super(nombre, apellido, direccion, rut);

        this.codigoColaborador = codigoColaborador;
        this.servicio = servicio;
        this.empresa = empresa;
    }

    public String getCodigoColaborador() {
        return codigoColaborador;
    }

    public void setCodigoColaborador(String codigoColaborador) {
        this.codigoColaborador = codigoColaborador;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    @Override
    public String mostrarResumen(){
        return "- Colaborador Externo - \n" + super.toString() + "\n Codigo Colaborador: " + codigoColaborador + "\n Servicio: " + servicio + "\n Empresa: " + empresa;
    }
}
