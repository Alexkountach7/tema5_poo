package org.example;

public class libro {
    private static int cantidad_libros = 0;
    private static int libros_disponibles = 0;
    private String titulo;
    private String Autor;
    private String libroID;
    private boolean disponible;

    public libro(String titulo, String autor) {
        this.titulo = titulo;
        this.Autor = autor;
        this.disponible = true;
        cantidad_libros++;
        this.libroID = calcularid();
        libros_disponibles++;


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

    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println("El libro ha sido prestado con exito");
            libros_disponibles = libros_disponibles - 1;
        } else {
            System.out.println("el libro esta prestado");
        }
    }

    public void devolver() {
        if (!disponible) {
            disponible = true;
            libros_disponibles = libros_disponibles + 1;
            System.out.println("el libro ha sido devuelto con exito");
        } else {
            System.out.println("no estaba prestado, no se puede devolver");
        }
    }

    public boolean isDisponible (){
        return disponible;
    }

    public static int getCantidad_libros() {
        return cantidad_libros;
    }
    public static int getLibros_disponibles() {
        return libros_disponibles;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public String getAutor() {
        return Autor;
    }
    public void setAutor(String Autor){
        this.Autor = Autor;
    }

    @Override
    public String toString (){
        return "titulo " +titulo +
                "Autor " +Autor+
                "disponible " +disponible+
                "cantidad de libro " +cantidad_libros+
                "libros disponibles " +libros_disponibles;
    }

    }
