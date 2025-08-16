import java.util.Date;

public class Inscripcion {
    private String codigoInscripcion;
    private Estudiante estudiante;
    private Grado grado;
    private Seccion seccion;
    private Date fechaInscripcion;

    public Inscripcion(String codigoInscripcion, Estudiante estudiante,
                       Grado grado, Seccion seccion, Date fechaInscripcion) {
        this.codigoInscripcion = codigoInscripcion;
        this.estudiante = estudiante;
        this.grado = grado;
        this.seccion = seccion;
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getCodigoInscripcion() { return codigoInscripcion; }
    public Estudiante getEstudiante() { return estudiante; }
    public Grado getGrado() { return grado; }
    public Seccion getSeccion() { return seccion; }
    public Date getFechaInscripcion() { return fechaInscripcion; }
}
