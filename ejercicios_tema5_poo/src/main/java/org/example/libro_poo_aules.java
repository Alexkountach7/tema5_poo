package org.example;

public class libro_poo_aules {
    private static int cantidadlibros = 0;
    private static int librosdisponibles = 0;
    private String titulo;
    private String autor;
    private boolean disponible;
    private String libroid;



    public libro_poo_aules(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        cantidadlibros++;
        librosdisponibles++;
        this.disponible =true;
        this.libroid = calcularid();

    }

    private String calcularid() {
        String numero = "";
        if (cantidadlibros<10){
            numero = "00" +cantidadlibros;
        } else if (cantidadlibros<100) {
            numero ="0" +cantidadlibros;
        }else {
            numero = String.valueOf(cantidadlibros);
        }
        return "lib"+numero;
    }

    public void prestar () {
        if (disponible){
            disponible = false;
            System.out.println("el libro ha sido prestad con exito");
            librosdisponibles = librosdisponibles-1;
        }else {
            System.out.println("no se puede prestar, ya esta prestado");
        }
    }

    public void devoler(){
        if (!disponible){
            disponible = true;
            System.out.println("el libro ha sido devuelto con exito");
            cantidadlibros = cantidadlibros+1;

        }else {
            System.out.println("el libro no ha sido devuelto");
        }

    }

    public boolean isDisponible () {
        return disponible;
    }

    public static int getCantidadlibros() {
        return cantidadlibros;
    }
    public static int getLibrosdisponibles(){
        return librosdisponibles;
    }
    @Override
    public String toString() {
        return "\nlibro " +titulo+
                "\nid "+libroid+
                "\ndisponible "+disponible+
                "\nautor "+autor;
    }
}
