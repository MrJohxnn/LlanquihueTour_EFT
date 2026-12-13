package model;

import utiles.Rut;

public class GuiaTuristico extends Persona {
    private String codigoGuia;
    private String especialidad;
    private String idioma;

    public GuiaTuristico(String nombre,
                         String apellido,
                         Direccion direccion,
                         Rut rut,
                         String codigoGuia,
                         String especialidad,
                         String idioma) {
        super(nombre, apellido, direccion, rut);

        this.codigoGuia = codigoGuia;
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    public String getCodigoGuia() {
        return codigoGuia;
    }

    public void setCodigoGuia(String codigoGuia) {
        this.codigoGuia = codigoGuia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String mostrarResumen() {
        return "- Guia Turistico - \n"
                + super.toString()
                + "\n Codigo Guia: " + codigoGuia
                + "\n Especialidad: " + especialidad
                + "\n Idioma: "
                + idioma;
    }
}
