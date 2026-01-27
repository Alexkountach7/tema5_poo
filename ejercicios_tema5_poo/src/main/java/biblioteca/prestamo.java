package biblioteca;

import java.time.LocalDateTime;

public class prestamo {
    private estudiante estudiante;
    -
    private libro libro ;
    private LocalDateTime fecha;

    public prestamo (Estudiante estudiante, libro libro){
        fecha = LocalDateTime.now();
        this.estudiante = estudiante;
        this.libro = libro;

    }
    public estudiante getEstudiante() {
        return estudiante;
    }
}
