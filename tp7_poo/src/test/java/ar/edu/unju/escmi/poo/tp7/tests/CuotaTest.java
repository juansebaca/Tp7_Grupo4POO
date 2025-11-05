package ar.edu.unju.escmi.poo.tp7.tests;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ar.edu.unju.escmi.poo.tp7.model.Credito;
import ar.edu.unju.escmi.poo.tp7.model.Cuota;
import ar.edu.unju.escmi.poo.tp7.model.TarjetaCredito;

public class CuotaTest {
    private Credito credito;
    private List<Cuota> cuotas;

    @BeforeEach
    void setUp() {
        TarjetaCredito t = new TarjetaCredito(1234567890123456L, 2000000);
        credito = new Credito(1200000, t);
        cuotas = credito.getCuotas();
    }

    @Test
    void testListaCuotasNoNula() {
        assertNotNull(cuotas);
    }

    @Test
    void testListaCuotasTiene30Elementos() {
        assertEquals(30, cuotas.size());
    }

    @Test
    void testNoSuperaCantidadMaximaDeCuotas() {
        assertTrue(cuotas.size() <= 30);
    }
}