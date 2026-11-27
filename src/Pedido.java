import java.util.ArrayList;

/**
 * Clase Pedido: Compra realizada por un cliente.
 */
public class Pedido {

    private String numeroPedido;
    private String fecha;
    private double valorEstimado;
    private String estado;
    private Cliente cliente;
    private ArrayList<DetallePedido> detalles;

    // Constructor vacio
    public Pedido() {
        this.detalles = new ArrayList<DetallePedido>();
    }

    // Constructor con todos los atributos
    public Pedido(String numeroPedido, String fecha, double valorEstimado, String estado, Cliente cliente) {
        this.numeroPedido = numeroPedido;
        this.fecha = fecha;
        this.valorEstimado = valorEstimado;
        this.estado = estado;
        this.cliente = cliente;
        this.detalles = new ArrayList<DetallePedido>();
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(double valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(ArrayList<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    // Agrega un detalle (zapato y cantidad) al pedido
    public void agregarDetalle(DetallePedido detalle) {
        detalles.add(detalle);
    }

    @Override
    public String toString() {
        return "Pedido ["
                + "numeroPedido=" + numeroPedido
                + ", fecha=" + fecha
                + ", valorEstimado=" + valorEstimado
                + ", estado=" + estado
                + ", cliente=" + cliente.getNombre()
                + "]";
    }
}
