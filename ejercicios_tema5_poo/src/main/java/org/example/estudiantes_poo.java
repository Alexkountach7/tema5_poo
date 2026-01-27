package org.example;

public class estudiantes_poo {

    private static int contador_alumnos = 0;
    private static int generar_nia = 0;

    private String nombre;
    private String curso;
    private String email;
    private int nia;
    private libro_poo_aules libro;

    public estudiantes_poo(String nombre, String curso, String email) {
        this.nombre = nombre;
        this.curso = curso;
        this.email = email;
        this.nia = generar_nia++;
        contador_alumnos++;
        this.libro = null;
    }

    public void setLibro(libro_poo_aules libro) {
        this.libro = libro;
    }

    public libro_poo_aules getLibro() {
        return libro;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", nia=" + nia +
                ", libro=" + (libro == null ? "ninguno" : libro) +
                '}';
    }
}
