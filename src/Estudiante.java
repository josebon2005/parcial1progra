import java.util.Date;

public class Estudiante {
    private String carnet;
    private String nombre;
    private String apellido;
    private Date fechaNacimiento;
    private String correoElectronico;
    private String telefono;

    public Estudiante(String carnet, String nombre, String apellido,
                      Date fechaNacimiento, String correoElectronico, String telefono) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
    }

    // Getters
    public String getCarnet() { return carnet; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public String getCorreoElectronico() { return correoElectronico; }
    public String getTelefono() { return telefono; }
}

