package ar.edu.unju.escmi.poo.tp7.model;

public class Producto {
    private long codigo;
    private String descripcion;
    private int stock;
    private double precioUnitario;
    private String origenFabricacion;

    public Producto(long codigo, String descripcion, int stock, double precioUnitario, String origenFabricacion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.origenFabricacion = origenFabricacion;
    }

    public long getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getStock() { return stock; }
    public double getPrecioUnitario() { return precioUnitario; }
    public String getOrigenFabricacion() { return origenFabricacion; }

    public void decrementarStock(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
        } else {
            throw new IllegalArgumentException("Cantidad mayor al stock disponible");
        }
    }
}