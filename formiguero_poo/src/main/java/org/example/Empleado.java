package org.example;

public class Empleado {
    private String id;
    private String nombre;
    private String cargo;
    private Empleado director;
    int contador_id = 0;
    public Empleado(String nombre, String cargo, Empleado director) {
        this.id = null;
        this.nombre = nombre;
        contador_id ++;
        this.cargo = null;
        this.director = director;

    }

    public String generarid() {
        String id_gen;
        if (contador_id<10){
            id_gen = "EP00" + contador_id;

        } else if (contador_id<100) {
            id_gen = "EP0" +contador_id;
        }else {
            id_gen = "EP" +contador_id;
        }
        return id_gen;
    }
    public String tipocargo (String cargo){
        if (cargo.equalsIgnoreCase("director") ||
                cargo.equalsIgnoreCase("tecnico") ||
                cargo.equalsIgnoreCase("presentador") ||
                cargo.equalsIgnoreCase("colaborador")){
            return cargo;
        }else{
          return "pte";
        }
    }
}



