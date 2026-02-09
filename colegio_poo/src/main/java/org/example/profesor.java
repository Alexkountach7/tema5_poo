package org.example;

import java.util.ArrayList;

public class profesor {
    private String nombre;
    private String asignatura;
    private ArrayList<alumno> alumnos;

public profesor(String nombre, String asignatura) {
    this.nombre = nombre;
    this.asignatura = asignatura;
    this.alumnos = new ArrayList<>();
}

public void añadiralumno(alumno uno) {
    alumnos.add(uno);
}
public void eliminaralumnos(alumno uno) {
    alumnos.remove(uno);
}

    public String getAsignatura() {
        return asignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<alumno> getAlumnos() {
        return alumnos;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public void setAlumnos(ArrayList<alumno> alumnos) {
        this.alumnos = alumnos;
    }

    @Override
    public String toString () {
    return "\nnombre " +nombre +
            "\nasignatura " +asignatura;
    }

    public void mostrarinfo (){
    System.out.println("--- informacion sobre los alumnos ----");
    for (alumno uno : alumnos){
        System.out.println("-" +uno);
    }
    }

}
