/**
 * Clase Trabajador: Empleado de la fabrica (todos los datos son obligatorios).
 */
public class Trabajador {

    private String nombre;
    private String apellido;
    private String tipoDocumento;
    private String numeroDocumento;
    private String direccion;
    private String telefono;
    private String correo;
    private String sexo;
    private String nivelFormacion;
    private Cargo cargo;
    private String turno;

    // Constructor vacio
    public Trabajador() {
    }

    // Constructor con todos los atributos
    public Trabajador(String nombre, String apellido, String tipoDocumento, String numeroDocumento, String direccion, String telefono, String correo, String sexo, String nivelFormacion, Cargo cargo, String turno) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.sexo = sexo;
        this.nivelFormacion = nivelFormacion;
        this.cargo = cargo;
        this.turno = turno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getNivelFormacion() {
        return nivelFormacion;
    }

    public void setNivelFormacion(String nivelFormacion) {
        this.nivelFormacion = nivelFormacion;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Trabajador ["
                + "nombre=" + nombre
                + ", apellido=" + apellido
                + ", tipoDocumento=" + tipoDocumento
                + ", numeroDocumento=" + numeroDocumento
                + ", direccion=" + direccion
                + ", telefono=" + telefono
                + ", correo=" + correo
                + ", sexo=" + sexo
                + ", nivelFormacion=" + nivelFormacion
                + ", cargo=" + cargo.getNombre()
                + ", turno=" + turno
                + "]";
    }
}
