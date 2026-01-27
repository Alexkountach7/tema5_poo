package org.example;

import java.time.LocalDateTime;

public class libro {

    private static int cantidad_libros = 0;
    private static int libros_disponibles = 0;

    private String titulo;
    private String Autor;
    private String libroID;
    private boolean disponible;

    private estudiante estudianteprestado;
    private editorial editorial;

    public libro(String titulo, String autor, editorial editorial) {
        this.titulo = titulo;
        this.Autor = autor;
        this.editorial = editorial;
        this.disponible = true;

        cantidad_libros++;
        this.libroID = calcularid();
        libros_disponibles++;

        this.estudianteprestado = null;
        editorial.añadirlibro(this);
    }

    private String calcularid() {
        if (cantidad_libros < 10) {
            return "lib00" + cantidad_libros;
        } else if (cantidad_libros < 100) {
            return "lib0" + cantidad_libros;
        } else {
            return "lib" + cantidad_libros;
        }
    }

    public prestamo prestar(estudiante e) {

        if (!disponible) {
            System.out.println("el libro esta prestado");
            return null;
        }

        if (e.getLibroprestado().contains(this)) {
            System.out.println("el estudiante ya tiene este libro");
            return null;
        }

        disponible = false;
        estudianteprestado = e;
        e.añadirlibro(this);
        libros_disponibles--;

        prestamo p = new prestamo(e, this, LocalDateTime.now());
        return p;
    }

    public void devolver() {
        if (disponible) {
            System.out.println("no estaba prestado");
            return;
        }

        estudianteprestado.borrarlibro(this);
        estudianteprestado = null;
        disponible = true;
        libros_disponibles++;

        System.out.println("el libro ha sido devuelto");
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public static int getCantidad_libros() {
        return cantidad_libros;
    }

    public static int getLibros_disponibles() {
        return libros_disponibles;
    }

    @Override
    public String toString() {
        return libroID + " " + titulo + " " + Autor;
    }
}
