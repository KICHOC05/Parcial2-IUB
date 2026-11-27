/**
 * Clase MateriaPrima: Material usado para fabricar zapatos.
 */
public class MateriaPrima {

    private String codigo;
    private String nombre;
    private String unidadMedida;
    private double stock;
    private Proveedor proveedor;
    private Bodega bodega;

    // Constructor vacio
    public MateriaPrima() {
    }

    // Constructor con todos los atributos
    public MateriaPrima(String codigo, String nombre, String unidadMedida, double stock, Proveedor proveedor, Bodega bodega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
        this.proveedor = proveedor;
        this.bodega = bodega;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    @Override
    public String toString() {
        return "MateriaPrima ["
                + "codigo=" + codigo
                + ", nombre=" + nombre
                + ", unidadMedida=" + unidadMedida
                + ", stock=" + stock
                + ", proveedor=" + proveedor.getRazonSocial()
                + ", bodega=" + bodega.getNombre()
                + "]";
    }
}
