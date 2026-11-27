/**
 * Clase Proveedor: Empresa que suministra materias primas.
 */
public class Proveedor {

    private String nit;
    private String razonSocial;
    private String telefono;
    private String correo;
    private String direccion;

    // Constructor vacio
    public Proveedor() {
    }

    // Constructor con todos los atributos
    public Proveedor(String nit, String razonSocial, String telefono, String correo, String direccion) {
        this.nit = nit;
        this.razonSocial = razonSocial;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Proveedor ["
                + "nit=" + nit
                + ", razonSocial=" + razonSocial
                + ", telefono=" + telefono
                + ", correo=" + correo
                + ", direccion=" + direccion
                + "]";
    }
}
