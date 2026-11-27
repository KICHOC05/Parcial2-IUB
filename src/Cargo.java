/**
 * Clase Cargo: Cargo que desempena un trabajador.
 */
public class Cargo {

    private int idCargo;
    private String nombre;
    private String descripcion;

    // Constructor vacio
    public Cargo() {
    }

    // Constructor con todos los atributos
    public Cargo(int idCargo, String nombre, String descripcion) {
        this.idCargo = idCargo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Cargo ["
                + "idCargo=" + idCargo
                + ", nombre=" + nombre
                + ", descripcion=" + descripcion
                + "]";
    }
}
