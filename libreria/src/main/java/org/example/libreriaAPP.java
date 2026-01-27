package org.example;

public class libreriaAPP {
    static void main() {
        editorial ed = new editorial("Anaya", "España");

        estudiante e1 = new estudiante("Alex", "1234", "1DAW");

        libro l1 = new libro("Java Básico", "Pepe", ed);
        libro l2 = new libro("POO en Java", "Ana", ed);

        prestamo p1 = l1.prestar(e1);
        System.out.println(p1);

        prestamo p2 = l2.prestar(e1);
        System.out.println(p2);

        l1.devolver();

        System.out.println("Libros disponibles: " + libro.getLibros_disponibles());
    }
}

