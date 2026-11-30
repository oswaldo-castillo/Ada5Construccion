
public class GestorInventario {

    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        // Validar que el descuento se encuentre entre 0 y 100.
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

    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        // El stock exacto también es suficiente.
        return stockActual >= cantidadSolicitada;
    }

    public String generarCodigoLote(String categoria, int numero) {

        if (categoria == null || categoria.isBlank()) {
            return null;
        }

        // Los números de lote deben ser positivos.
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
