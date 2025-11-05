package ar.edu.unju.escmi.poo.tp7.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ar.edu.unju.escmi.poo.tp7.model.Producto;

public class StockTest {
    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto(1001L, "Heladera", 10, 450000, "Argentina");
    }

    @Test
    void testDecrementoStock() {
        int cantidadVendida = 3;
        int stockInicial = producto.getStock();
        producto.decrementarStock(cantidadVendida);
        assertEquals(stockInicial - cantidadVendida, producto.getStock());
    }
}