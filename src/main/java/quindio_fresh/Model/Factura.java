package quindio_fresh.Model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class Factura {
    private static final double IVA = 0.19;

    public static void generarFactura(Pedido pedido, double descuento, double costoEnvio) {
        System.out.println("\n========== FACTURA ==========");
        System.out.println("Supermercado: Quindío Fresh");
        System.out.println("Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()));
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("\nProductos:");

        double subtotal = 0;
        for (Map.Entry<Producto, Integer> entry : pedido.getProductos().entrySet()) {
            double precio = entry.getKey().getPrecio();
            int cantidad = entry.getValue();
            double totalProducto = precio * cantidad;
            subtotal += totalProducto;
            System.out.println("- " + entry.getKey().getNombre() + " x" + cantidad + " = $" + totalProducto);
        }

        System.out.println("\nSubtotal: $" + subtotal);

        if (descuento > 0) {
            double valorDescuento = subtotal * descuento;
            subtotal -= valorDescuento;
            System.out.println("Descuento aplicado: -" + (int)(descuento * 100) + "% = $" + valorDescuento);
        }

        double iva = subtotal * IVA;
        double totalFinal = subtotal + iva + costoEnvio;

        System.out.println("IVA (19%): $" + iva);
        if (costoEnvio > 0) {
            System.out.println("Costo de envío: $" + costoEnvio);
        } else {
            System.out.println("Recogida en tienda (sin costo de envío)");
        }
        System.out.println("TOTAL A PAGAR: $" + totalFinal);
        System.out.println("=============================\n");
    }
}
