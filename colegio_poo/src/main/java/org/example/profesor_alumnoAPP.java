package org.example;

public class profesor_alumnoAPP {
    static void main() {

        profesor profesor = new profesor("rafael", "arquitectura");
        profesor profesor1 = new profesor("enric", "telecomputacion");
        alumno alumno1 = new alumno("jorge", "54654d");
        alumno alumno2 = new alumno("guillermo", "6555454a");
        alumno alumno3 = new alumno("pablo", "545454q");

        profesor.añadiralumno(alumno1);
        profesor.añadiralumno(alumno2);
        profesor.añadiralumno(alumno3);

        profesor.mostrarinfo();

    }
}
