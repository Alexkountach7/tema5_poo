package org.example;

public class app_estudiantes {
    static void main(String[] args) {
        estudiantes_poo estudiante1 = new estudiantes_poo("alex", "1dedaw", "alex@alu.edu.gva.es");
        System.out.println(estudiante1.toString());

        estudiantes_poo estudiante2 = new estudiantes_poo("jose","2dedaw","alex@alu.edu.gva.es");
        System.out.println(estudiante2.toString());

        System.out.println(estudiante1.getNia());
        System.out.println(estudiante2.getNia());
        System.out.println(estudiante2.getNia());
        System.out.println(estudiantes_poo.total_estudiantes());
        }
    }

