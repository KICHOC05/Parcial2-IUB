/**
 * Clase DetallePedido: Zapatos incluidos en un pedido.
 */
public class DetallePedido {

    private Zapato zapato;
    private int cantidad;

    // Constructor vacio
    public DetallePedido() {
    }

    // Constructor con todos los atributos
    public DetallePedido(Zapato zapato, int cantidad) {
        this.zapato = zapato;
        this.cantidad = cantidad;
    }

    public Zapato getZapato() {
        return zapato;
    }

    public void setZapato(Zapato zapato) {
        this.zapato = zapato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "DetallePedido ["
                + "zapato=" + zapato.getNombreModelo()
                + ", cantidad=" + cantidad
                + "]";
    }
}
