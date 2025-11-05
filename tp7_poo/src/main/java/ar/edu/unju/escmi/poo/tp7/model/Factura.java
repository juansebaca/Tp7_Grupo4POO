package ar.edu.unju.escmi.poo.tp7.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Factura {
    private LocalDate fecha;
    private long nroFactura;
    private List<Detalle> detalles = new ArrayList<>();
    private double total;

    public Factura(long nroFactura) {
        this.nroFactura = nroFactura;
        this.fecha = LocalDate.now();
    }

    public void agregarDetalle(Detalle d) {
        detalles.add(d);
        total += d.getImporte();
    }

    public double getTotal() { return total; }
    public List<Detalle> getDetalles() { return detalles; }
    public long getNroFactura() { return nroFactura; }
}