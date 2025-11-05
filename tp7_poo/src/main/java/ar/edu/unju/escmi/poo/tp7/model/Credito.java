package ar.edu.unju.escmi.poo.tp7.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Credito {
    private double montoTotal;
    private TarjetaCredito tarjeta;
    private Factura factura;
    private List<Cuota> cuotas = new ArrayList<>();

    public Credito(double montoTotal, TarjetaCredito tarjeta) {
        this.montoTotal = montoTotal;
        this.tarjeta = tarjeta;
        generarCuotas();
        generarFactura();
    }

    private void generarCuotas() {
        int totalCuotas = 30;
        double montoCuota = montoTotal / totalCuotas;
        for (int i = 1; i <= totalCuotas; i++) {
            cuotas.add(new Cuota(i, montoCuota, LocalDate.now(), LocalDate.now().plusMonths(i)));
        }
    }

    private void generarFactura() {
        factura = new Factura(System.currentTimeMillis());
        Producto p = new Producto(1, "Compra Ahora 30", 1, montoTotal, "Argentina");
        factura.agregarDetalle(new Detalle(p, 1));
    }

    public List<Cuota> getCuotas() { return cuotas; }
    public double getMontoTotal() { return montoTotal; }
    public Factura getFactura() { return factura; }
    public TarjetaCredito getTarjeta() { return tarjeta; }
}