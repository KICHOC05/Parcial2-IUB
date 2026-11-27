/**
 * Clase Factura: Factura emitida a partir de un pedido.
 */
public class Factura {

    private String numeroFactura;
    private String fechaEmision;
    private double subtotal;
    private double impuestos;
    private double total;
    private String metodoPago;
    private Pedido pedido;

    // Constructor vacio
    public Factura() {
    }

    // Constructor con todos los atributos
    public Factura(String numeroFactura, String fechaEmision, double subtotal, double impuestos, double total, String metodoPago, Pedido pedido) {
        this.numeroFactura = numeroFactura;
        this.fechaEmision = fechaEmision;
        this.subtotal = subtotal;
        this.impuestos = impuestos;
        this.total = total;
        this.metodoPago = metodoPago;
        this.pedido = pedido;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(double impuestos) {
        this.impuestos = impuestos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public String toString() {
        return "Factura ["
                + "numeroFactura=" + numeroFactura
                + ", fechaEmision=" + fechaEmision
                + ", subtotal=" + subtotal
                + ", impuestos=" + impuestos
                + ", total=" + total
                + ", metodoPago=" + metodoPago
                + ", pedido=" + pedido.getNumeroPedido()
                + "]";
    }
}
