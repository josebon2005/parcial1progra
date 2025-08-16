public class Seccion {
    private String codigoSeccion;
    private String descripcion;

    public Seccion(String codigoSeccion, String descripcion) {
        this.codigoSeccion = codigoSeccion;
        this.descripcion = descripcion;
    }

    public String getCodigoSeccion() { return codigoSeccion; }
    public String getDescripcion() { return descripcion; }
}
