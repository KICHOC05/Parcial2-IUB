/**
 * Clase Devolucion: Devolucion de zapatos por defectos.
 */
public class Devolucion {

    private String idDevolucion;
    private String fecha;
    private String motivo;
    private int cantidadDevuelta;
    private String estado;
    private Pedido pedido;
    private Factura factura;

    // Constructor vacio
    public Devolucion() {
    }

    // Constructor con todos los atributos
    public Devolucion(String idDevolucion, String fecha, String motivo, int cantidadDevuelta, String estado, Pedido pedido, Factura factura) {
        this.idDevolucion = idDevolucion;
        this.fecha = fecha;
        this.motivo = motivo;
        this.cantidadDevuelta = cantidadDevuelta;
        this.estado = estado;
        this.pedido = pedido;
        this.factura = factura;
    }

    public String getIdDevolucion() {
        return idDevolucion;
    }

    public void setIdDevolucion(String idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getCantidadDevuelta() {
        return cantidadDevuelta;
    }

    public void setCantidadDevuelta(int cantidadDevuelta) {
        this.cantidadDevuelta = cantidadDevuelta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    @Override
    public String toString() {
        return "Devolucion ["
                + "idDevolucion=" + idDevolucion
                + ", fecha=" + fecha
                + ", motivo=" + motivo
                + ", cantidadDevuelta=" + cantidadDevuelta
                + ", estado=" + estado
                + ", pedido=" + pedido.getNumeroPedido()
                + ", factura=" + (factura == null ? "ninguna" : factura.getNumeroFactura())
                + "]";
    }
}
