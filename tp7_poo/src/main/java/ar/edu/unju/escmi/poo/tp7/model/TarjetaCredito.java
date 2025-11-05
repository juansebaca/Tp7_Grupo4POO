package ar.edu.unju.escmi.poo.tp7.model;

public class TarjetaCredito {
    private long numero;
    private double montoDisponible;

    public TarjetaCredito(long numero, double montoDisponible) {
        this.numero = numero;
        this.montoDisponible = montoDisponible;
    }

    public long getNumero() { return numero; }
    public double getMontoDisponible() { return montoDisponible; }

    public void descontar(double monto) {
        this.montoDisponible -= monto;
    }
}