package org.example;

public class ejercicio_libro_poo {
    private static int cantidadlibros = 1;
    private static int libros_disponibles = 0;
    private String titulo;
    private String autor;
    private String libro_id;
    private boolean estado_libro;

    public ejercicio_libro_poo() {
        this.titulo = "";
        this.autor = "";
        this.estado_libro = true;
        this.libro_id = "";
    }

    public int calcularid() {
        cantidadlibros++;
        System.out.println("lIB00" + cantidadlibros);
        return cantidadlibros;
    }

    public boolean isEstado_libro() {
        if (!estado_libro) {
            estado_libro = false;
            System.out.println("el libro ha sido prestado con exito");
        }
        return estado_libro;
    }
}
