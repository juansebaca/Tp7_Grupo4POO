package ar.edu.unju.escmi.poo.tp7.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ar.edu.unju.escmi.poo.tp7.model.Credito;
import ar.edu.unju.escmi.poo.tp7.model.Factura;
import ar.edu.unju.escmi.poo.tp7.model.TarjetaCredito;

public class CreditoTest {

    private Credito credito;
    private Factura factura;
    private TarjetaCredito tarjeta;

    @BeforeEach
    void setUp() {
        tarjeta = new TarjetaCredito(1234567890123456L, 2000000);
        credito = new Credito(1200000, tarjeta);
        factura = credito.getFactura();
    }

    @Test
    void testMontoTotalNoSuperaLimite() {
        assertTrue(credito.getMontoTotal() <= 1500000);
    }

    @Test
    void testSumaDetallesIgualTotalFactura() {
        double suma = factura.getDetalles().stream().mapToDouble(d -> d.getImporte()).sum();
        assertEquals(factura.getTotal(), suma, 0.01);
    }

    @Test
    void testMontoNoSuperaDisponible() {
        double monto = credito.getMontoTotal();
        assertTrue(monto <= tarjeta.getMontoDisponible() + monto);
    }
}