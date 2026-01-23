package org.example;

public class videojuego_poo_chat {
    private String titulo;
    private int horasjugadas;
    private boolean completado;

    public videojuego_poo_chat(String titulo) {
        this.titulo = titulo;
        this.horasjugadas = 0;
        this.completado = false;
    }

    public videojuego_poo_chat(){
        this.titulo = "sin titulo";
        this.horasjugadas = 0;
        this.completado = false;
    }
    // porque el metodo necesita saber cuantas horas quieres jugar por ejemplo jugar tres horas
    // es un void porque el metodo no devuelve un valor, modifica el estado del objeto.
    public void jugar  (int horas) {
        if (horas>0){
            horasjugadas = horasjugadas + horas;
            System.out.println("las horas juegadas son" +horasjugadas);
        }else {
            System.out.println("el valor debe ser positivo");
        }
        // si el metodo camia el objeto es void
        // si el metodo informa --> devuelve alg
    }

    // ordenas es void
    // preguntas es boolean si o no
    // encender() -->void accion
    // estaencendido() boolean ---> pregunta
    public void Completado() {
            completado = true;
            System.out.println("el juego ha sido completado");

        }
        public String getTitulo(){
        return  titulo;
        }
        public int getHorasjugadas() {
        return horasjugadas;
        }
        public boolean isCompletado() {
        return completado;
        }

        public void setTitulo(String titulo) {
        this.titulo = titulo;
        }
    }

