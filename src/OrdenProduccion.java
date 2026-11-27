/**
 * Clase OrdenProduccion: Orden para fabricar zapatos.
 */
public class OrdenProduccion {

    private String numeroOrden;
    private String fechaInicio;
    private String fechaEstimadaEntrega;
    private int cantidadFabricar;
    private String estado;
    private Zapato zapato;
    private Trabajador trabajador;

    // Constructor vacio
    public OrdenProduccion() {
    }

    // Constructor con todos los atributos
    public OrdenProduccion(String numeroOrden, String fechaInicio, String fechaEstimadaEntrega, int cantidadFabricar, String estado, Zapato zapato, Trabajador trabajador) {
        this.numeroOrden = numeroOrden;
        this.fechaInicio = fechaInicio;
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
        this.cantidadFabricar = cantidadFabricar;
        this.estado = estado;
        this.zapato = zapato;
        this.trabajador = trabajador;
    }

    public String getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(String numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaEstimadaEntrega() {
        return fechaEstimadaEntrega;
    }

    public void setFechaEstimadaEntrega(String fechaEstimadaEntrega) {
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }

    public int getCantidadFabricar() {
        return cantidadFabricar;
    }

    public void setCantidadFabricar(int cantidadFabricar) {
        this.cantidadFabricar = cantidadFabricar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Zapato getZapato() {
        return zapato;
    }

    public void setZapato(Zapato zapato) {
        this.zapato = zapato;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    @Override
    public String toString() {
        return "OrdenProduccion ["
                + "numeroOrden=" + numeroOrden
                + ", fechaInicio=" + fechaInicio
                + ", fechaEstimadaEntrega=" + fechaEstimadaEntrega
                + ", cantidadFabricar=" + cantidadFabricar
                + ", estado=" + estado
                + ", zapato=" + zapato.getNombreModelo()
                + ", trabajador=" + trabajador.getNombre()
                + "]";
    }
}
