package ar.edu.unju.escmi.poo.tp7.model;

import java.time.LocalDate;

public class Cuota {
    private int nroCuota;
    private double monto;
    private LocalDate fechaGeneracion;
    private LocalDate fechaVencimiento;

    public Cuota(int nroCuota, double monto, LocalDate fechaGeneracion, LocalDate fechaVencimiento) {
        this.nroCuota = nroCuota;
        this.monto = monto;
        this.fechaGeneracion = fechaGeneracion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getMonto() { return monto; }
}