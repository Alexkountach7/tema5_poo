package org.example;

import java.util.ArrayList;

public class Programa {
    private String nombre;
    private Cadena cadena;
    private int temporadas;
    private ArrayList<Empleado> listaEmpleados;
    private ArrayList<Invitado> listaInvitados;
    private Empleado director;


    public Programa(String nombre, Cadena cadena, String director) {
    this.nombre = nombre;
    this.cadena = cadena;
    this.director = new Empleado(director,"director", null);
    this.temporadas =0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Cadena getCadena() {
        return cadena;
    }

    @Override
    public String toString() {
        return "nombre "+nombre+
                "cadena "+cadena;
    }
}