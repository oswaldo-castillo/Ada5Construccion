
/**
 * Clase para realizar operaciones básicas del inventario.
 *
 * @author Oswaldo Castillo Machado
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calcula el precio final aplicando el descuento correspondiente.
     * Los clientes frecuentes reciben un 5% adicional.
     *
     * @param precioBase precio original del producto.
     * @param porcentajeDescuento porcentaje de descuento (0 a 100).
     * @param esClienteFrecuente indica si el cliente es frecuente.
     * @return precio final del producto.
     * @throws IllegalArgumentException si el precio es negativo
     *         o el descuento no está entre 0 y 100.
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento,
            boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Comprueba si hay suficientes productos en existencia.
     *
     * @param stockActual productos disponibles.
     * @param cantidadSolicitada productos solicitados.
     * @return true si hay suficiente stock, false en caso contrario.
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código para identificar un lote.
     *
     * @param categoria categoría del producto.
     * @param numero número del lote.
     * @return código generado o null si la categoría es inválida.
     * @throws IllegalArgumentException si el número es cero o negativo
     *         y la categoría es válida.
     */
    public String generarCodigoLote(String categoria, int numero) {

        if (categoria == null || categoria.isBlank()) {
            return null;
        }

        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
