
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    @Test
    void calcularPrecioFinal_conDescuentosValidos_retornaPrecioCorrecto() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultadoCero = gestor.calcularPrecioFinal(200, 0, true);
        double resultadoCien = gestor.calcularPrecioFinal(500, 100, false);

        // Assert
        assertEquals(190.0, resultadoCero, 0.0001);
        assertEquals(0.0, resultadoCien, 0.0001);
    }

    @Test
    void calcularPrecioFinal_conDatosInvalidos_lanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(-50, 10, false));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, -15, false));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, 110, false));
    }

    @Test
    void hayStockSuficiente_conCasosLimite_retornaResultadoCorrecto() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertTrue(gestor.hayStockSuficiente(10, 10));
        assertFalse(gestor.hayStockSuficiente(9, 10));
        assertFalse(gestor.hayStockSuficiente(10, 0));
    }

    @Test
    void generarCodigoLote_conCasosValidosEInvalidos_retornaResultadoCorrecto() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act y Assert
        assertNull(gestor.generarCodigoLote(null, 5));
        assertNull(gestor.generarCodigoLote("   ", 5));

        assertEquals("BEBIDAS-7",
                gestor.generarCodigoLote("  bebidas  ", 7));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("lotes", 0));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("lotes", -2));
    }
}
