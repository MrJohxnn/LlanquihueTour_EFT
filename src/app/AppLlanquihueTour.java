/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import data.CargarPersonas;
import model.Cliente;
import model.Empleado;
import model.Direccion;
import model.Persona;
import service.GestionPersonas;
import utiles.Rut;
import data.GestorEntidades;
import model.GuiaTuristico;
import model.ColaboradorExterno;
import model.Vehiculo;
import ui.MenuPrincipal;

/**
 * Clase principal de la app Llanquihue Tour.
 * 
 * Permite ejecutar el programa y comprobar el funcionamiento
 * de las clases mediante la creación de objetos Cliente y Empleado.
 * 
 * Se utilizan los objetos Direccion y Rut asociados a cada persona,
 * demostrando los conceptos deherencia y composición.
 * 
 * @author Hxru
 * @version 2.0
 */
public class AppLlanquihueTour {
    /**
     * Punto de entrada principal de la aplicación.
     * 
     * Crea objetos de tipo Direccion y Rut para registrar
     * los datos de un cliente o un empleado.
     * 
     * Posteriormente, muestra sus datos en consola
     * utilizando los métodos toString().
     * 
     * @param args Argumentos recibos desde la línea de comandos.
     */
    public static void main(String[] args){
        // Incorporación de los datos de la primera persona, en este caso, un cliente
        /*
        Direccion direccionC1= new Direccion("Los Alerces", 125, "Puerto Varas", "Puerto Varas");
        Rut rutC1 = new Rut(12345678, '5');
        Cliente cliente1 = new Cliente("Pedro", "Gonzalez", direccionC1, rutC1, "CLI001", true);
        
        // Incorporación de datos de segunda persona, para un empleado
        Direccion direccionE1= new Direccion("San Francisco", 450, "Puerto Varas", "Puerto Varas");
        Rut rutE1 = new Rut(87654321, '4');
        Empleado empleado1 = new Empleado("Juan", "Perez", direccionE1, rutE1, "EMP001", "Chofer", 850000);
        
        System.out.println("--------Nuevo registro--------");
        System.out.println(cliente1);
        System.out.println("\n--------Nuevo registro--------");
        System.out.println(empleado1);
        */
        
        
        // Datos para probar nuevos ingresos (eliminar /* y */ para realizar pruebas)
        /*
        // Incorporación de los datos de luna tercera persona, para un cliente
        Direccion direccionC2= new Direccion("Las Acacias", 307, "Frutillar", "Frutillar");
        Rut rutC2 = new Rut(11222333, 'k');
        Cliente cliente2 = new Cliente("Pablo", "Marmol", direccionC2, rutC2, "CLI002", true);
        
        // Incorporación de datos de segunda persona, para un empleado
        Direccion direccionE2= new Direccion("Lago Llanquihue", 660, "Puerto Varas", "Puerto Varas");
        Rut rutE2 = new Rut(44555666, 'K');
        Empleado empleado2 = new Empleado("Jaime", "Zuniga", direccionE2, rutE2, "EMP002", "Chofer", 850000);
        
        System.out.println("\n--------Nuevo registro--------");
        System.out.println(cliente2);
        System.out.println("\n--------Nuevo registro--------");
        System.out.println(empleado2);
        */
        
        //Pruebas de validación de rut
        /*
        System.out.println("\n--- PRUEBA DE VALIDACION DE RUT ---");

        Rut rutValido = new Rut(12345678, '5');
        Rut rutInvalido = new Rut(12345678, '9');

        System.out.println("RUT 1: " + rutValido);
        System.out.println("Es valido?: " + rutValido.esValido());

        System.out.println("RUT 2: " + rutInvalido);
        System.out.println("Es valido?: " + rutInvalido.esValido());
        */
        
        //Pruebas de registros duplicados
        /*
        System.out.println("\n--- PRUEBA GESTION DE PERSONAS ---");

        GestionPersonas gestion = new GestionPersonas();

        // Primera inscripción
        System.out.println("Primer registro:");
        System.out.println(gestion.agregarPersona(cliente1));

        // Intentamos registrar nuevamente al mismo cliente
        System.out.println("\nRegistro duplicado:");
        System.out.println(gestion.agregarPersona(cliente1));

        // Mostramos los registros
        System.out.println("\nPersonas registradas:");
        gestion.mostrarPersonas();
        */
        
        System.out.println("\n--- CARGA DE ARCHIVO TXT ---");
        
        GestionPersonas gestion = new GestionPersonas();
        CargarPersonas carga = new CargarPersonas();
        carga.cargarArchivo("personas.txt", gestion);
        
       
        System.out.println("\n--- PERSONAS CARGADAS ---"); //Muestra personas cargadas
        gestion.mostrarPersonas();
        
        System.out.println("\n--- PRUEBA DE FILTROS ---"); //Muestra a las personas diferenciadas según el tipo de usuario (cliente o empleado)

        gestion.mostrarClientes();

        gestion.mostrarEmpleados();
        
        System.out.println("\n--- BUSQUEDA POR RUT ---"); //Busca a personas por rut

        Persona encontrada = gestion.buscarPorRut("12.345.678-5");

        if (encontrada != null) {
            System.out.println("Persona encontrada:");
            System.out.println(encontrada);
        }

        else {
            System.out.println("No se encontró una persona con ese RUT.");
        }

        // Pruebas de entidades EP3
        GestorEntidades gestor = new GestorEntidades();
        // Guía turístico
        Direccion direccionG1 = new Direccion("Los Arrayanes", 150, "Puerto Varas", "Puerto Varas");
        Rut rutG1 = new Rut(11111111, '1');
        GuiaTuristico guia1 = new GuiaTuristico("Carlos", "Vargas", direccionG1, rutG1, "G001", "Senderismo", "Ingles");

        // Colaborador Externo
        Direccion direccionCE1 = new Direccion("Los Lagos", 250, "Frutillar", "Frutillar");
        Rut rutCE1 = new Rut(22222222, '2');
        ColaboradorExterno colaborador1 = new ColaboradorExterno("Maria", "Soto", direccionCE1, rutCE1, "CE001", "Fotografia", "Turismo Austral");

        // Vehículos
        Vehiculo vehiculo1 = new Vehiculo("ABCD12", "Mercedes-Benz", "Sprinter", "Minibus", 15);
        Vehiculo vehiculo2 = new Vehiculo("EFGH34", "Hyundai", "H1", "Van", 9);

        // Agregar entidades al gestor
        gestor.agregarEntidad(guia1);
        gestor.agregarEntidad(colaborador1);
        gestor.agregarEntidad(vehiculo1);
        gestor.agregarEntidad(vehiculo2);

        // Mostrar los resultados
        System.out.println("\n--- ENTIDADES REGISTRADAS ---");
        System.out.println(gestor.listarEntidades());

        System.out.println("\n--- RESUMEN DE ENTIDADES ---");
        System.out.println(gestor.resumenEntidades());

        System.out.println(gestor.resumenEntidades());

        MenuPrincipal menu = new MenuPrincipal(gestor);
        menu.mostrarMenu();
    }
}
