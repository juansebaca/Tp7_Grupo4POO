package ar.edu.unju.escmi.poo.tp7.model;

public class Detalle {
    private int cantidad;
    private double importe;
    private Producto producto;

    public Detalle(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.importe = cantidad * producto.getPrecioUnitario();
    }

    public int getCantidad() { return cantidad; }
    public double getImporte() { return importe; }
    public Producto getProducto() { return producto; }
}