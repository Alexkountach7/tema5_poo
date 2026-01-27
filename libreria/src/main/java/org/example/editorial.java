package org.example;

import java.util.ArrayList;

public class editorial {

    private String nombre;
    private String pais;
    private ArrayList<libro> librospublicados;

    public editorial(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.librospublicados = new ArrayList<>();
    }

    public void añadirlibro(libro l) {
        librospublicados.add(l);
    }

    public void borrarlibro(libro l) {
        librospublicados.remove(l);
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public ArrayList<libro> getLibrospublicados() {
        return librospublicados;
    }

    @Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}
