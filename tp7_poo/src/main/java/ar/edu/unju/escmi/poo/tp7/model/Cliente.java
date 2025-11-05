package ar.edu.unju.escmi.poo.tp7.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private long dni;
    private String nombre;
    private String direccion;
    private String telefono;
    private List<Factura> facturas = new ArrayList<>();

    public Cliente(long dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    public long getDni() { return dni; }
    public String getNombre() { return nombre; }
    public void agregarFactura(Factura f) { facturas.add(f); }
    public List<Factura> getFacturas() { return facturas; }
}