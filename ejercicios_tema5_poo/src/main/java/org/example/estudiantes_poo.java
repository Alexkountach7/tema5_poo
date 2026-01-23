package org.example;

public class estudiantes_poo {
    private static int contador_alumnos = 0;
    private static int generar_nia = 0;
    // es static pertenece a la clase, es final constante no cambia, guarda el patron del correo
    private static final String correo_format = "^[A-Za-z0-9+_.-]+@alu.edu.gva.es$";
    private String nombre;
    private String curso;
    private String email;
    private int nia;

    public estudiantes_poo(String nombre,String curso, String email) {
        this.nombre = nombre;
        contador_alumnos++;
        this.nia = generar_nia;
        generar_nia++;
        this.curso = curso;
        this.email = email;

    }
    public estudiantes_poo(String nombre){
        this(nombre,"","");
    }

    // los metodos static no dependen de los objetos, por eso se llaman con el nombre de la clase
    public static boolean validar_correo(String correo) {

        return correo.matches(correo_format);
    }

    public estudiantes_poo() {
        this.nombre = "";
        this.curso = "";
        this.email = "";
        this.nia = generar_nia;
        generar_nia++;
        contador_alumnos++;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", curso='" + curso + '\'' +
                ", nia=" + nia +
                ", email='" + email + '\'' +
                '}';
    }
    public static int total_estudiantes (){
        return contador_alumnos;
    }

    // static se usa cuando un atributo o metodo pertenece a la clase
    // y no a los objetos
    // final ==Se usa para contantes que no deben cambiar
    // tostring permite definir comos e muestra un objeto cuando se imprime
    // constructor garantiza que el objeto se crea en un estado valido
    public String getNombre() {
        return nombre;
    }

    public String getCurso() {
        return curso;
    }

    public String getEmail() {
        return email;
    }

    public int getNia() {
        return nia;
    }

    // un setter sirve para modificar un atributo privado desde fuera de la clase, de forma controlada
    // devuelve void, recibe un parametro, usa this.atributo = parametro
    public void setnombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setEmail(String email) {
        if (validar_correo(email)) {
            this.email = email;
        } else {
            System.out.println("correo no valido");
        }

        // los setter permiten modificar atributos privados mateniendo el encapsulamiento


    }

}




