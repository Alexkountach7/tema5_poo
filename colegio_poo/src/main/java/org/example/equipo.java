package org.example;

import java.util.ArrayList;

public class equipo {
    private String nombre;
    private String ciudad;
    private ArrayList<jugador> jugadores;

    public equipo(String nombre, String ciudad) {
        this.nombre= nombre;
        this.ciudad = ciudad;
        this.jugadores = new ArrayList<>();
    }

    public void añadirjugador (jugador uno) {
        jugadores.add(uno);
    }

    public void eliminarjugador (jugador uno) {
        jugadores.remove(uno);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public ArrayList<jugador> getJugadores() {
        return jugadores;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void mostrarjugadores() {

    }
}
