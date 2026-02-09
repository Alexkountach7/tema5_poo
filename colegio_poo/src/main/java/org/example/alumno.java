package org.example;

public class alumno {
    private String nombre;
    private String nia;

    public alumno(String nombre, String nia) {
        this.nia = nia;
        this.nombre = nombre;

    }

    public String getNia() {
        return nia;
    }
    public String getNombre(){
        return nombre;
    }

    public void setNia(String nia) {
        this.nia = nia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "nombre " +nombre +
                "nia " +nia;
    }
}
