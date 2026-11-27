package iub.parcial2;


import java.util.ArrayList;


public class Zapato {

    private String referencia;
    private String nombreModelo;
    private int talla;
    private String color;
    private double precioUnitario;
    private ArrayList<MateriaPrima> materiasPrimas;

 
    public Zapato() {
        this.materiasPrimas = new ArrayList<MateriaPrima>();
    }

    public Zapato(String referencia, String nombreModelo, int talla, String color, double precioUnitario) {
        this.referencia = referencia;
        this.nombreModelo = nombreModelo;
        this.talla = talla;
        this.color = color;
        this.precioUnitario = precioUnitario;
        this.materiasPrimas = new ArrayList<MateriaPrima>();
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public ArrayList<MateriaPrima> getMateriasPrimas() {
        return materiasPrimas;
    }

    public void setMateriasPrimas(ArrayList<MateriaPrima> materiasPrimas) {
        this.materiasPrimas = materiasPrimas;
    }

    public void agregarMateriaPrima(MateriaPrima materia) {
        materiasPrimas.add(materia);
    }

    @Override
    public String toString() {
        return "Zapato ["
                + "referencia=" + referencia
                + ", nombreModelo=" + nombreModelo
                + ", talla=" + talla
                + ", color=" + color
                + ", precioUnitario=" + precioUnitario
                + "]";
    }
}
