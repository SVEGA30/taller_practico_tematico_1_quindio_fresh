package quindio_fresh;

import java.util.Scanner;
import quindio_fresh.Model.*;
import quindio_fresh.Utils.DataUtil;
import quindio_fresh.Builder.PedidoBuilder;
import quindio_fresh.ModelFactory.*;
import quindio_fresh.Services.IMetodoPago;
import quindio_fresh.Services.INotificador;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bienvenido a Quindío Fresh ===\n");
        System.out.println("1. Registrarse");
        System.out.println("2. Iniciar sesión");
        System.out.print("Seleccione: ");
        int opcion = Integer.parseInt(sc.nextLine());

        Cliente cliente = null;

        // registro / login
        if (opcion == 1) {
            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Ingrese email: ");
            String email = sc.nextLine();
            System.out.print("Ingrese teléfono: ");
            String telefono = sc.nextLine();

            cliente = new Cliente(nombre, email, telefono);

            System.out.print("Ingrese número de tarjeta: ");
            String tarjeta = sc.nextLine();
            System.out.print("Cree una clave de 4 dígitos: ");
            String clave = sc.nextLine();
            cliente.agregarTarjeta(tarjeta, clave);

            DataUtil.registrarCliente(cliente);

            System.out.println("Registro exitoso. Ahora puede continuar con su pedido.");
        } else if (opcion == 2) {
            boolean loginExitoso = false;
            while (!loginExitoso) {
                System.out.print("Ingrese email: ");
                String email = sc.nextLine();
                System.out.print("Ingrese teléfono: ");
                String telefono = sc.nextLine();

                cliente = DataUtil.buscarClientePorEmail(email);

                if (cliente == null || !cliente.getTelefono().equals(telefono)) {
                    System.out.println("Credenciales incorrectas. Inténtelo de nuevo.\n");
                } else {
                    System.out.println("Bienvenido de nuevo, " + cliente.getNombre());
                    loginExitoso = true;
                }
            }
        } else {
            System.out.println("Opción inválida.");
            sc.close();
            return;
        }

        // Catalogo 
        boolean salirCatalogo = false;
        while (!salirCatalogo) {
            System.out.println("\n=== Catálogo de productos ===");
            System.out.println("1. Frutas");
            System.out.println("2. Verduras");
            System.out.println("3. Granos");
            System.out.println("4. Carnes");
            System.out.println("5. Cafés");
            System.out.println("6. Continuar con la creación del pedido");
            System.out.print("Seleccione una opción: ");
            int opcionCat = Integer.parseInt(sc.nextLine());

            String categoriaSeleccionada = null;
            switch (opcionCat) {
                case 1: categoriaSeleccionada = "Frutas"; break;
                case 2: categoriaSeleccionada = "Verduras"; break;
                case 3: categoriaSeleccionada = "Granos"; break;
                case 4: categoriaSeleccionada = "Carnes"; break;
                case 5: categoriaSeleccionada = "Cafés"; break;
                case 6: salirCatalogo = true; continue;
                default:
                    System.out.println("Opción inválida");
                    continue;
            }

            System.out.println("\n--- " + categoriaSeleccionada + " ---");
            for (Producto p : DataUtil.obtenerProductosPorCategoria(categoriaSeleccionada)) {
                System.out.println(p.getSku() + " - " + p.getNombre() + " ($" + p.getPrecio() + ")");
            }

            System.out.println("\n(Escriba 'volver' para regresar)");
            sc.nextLine();
        }

        // Crear pedido
        PedidoBuilder builder = new PedidoBuilder(cliente);
        boolean agregarMas = true;
        while (agregarMas) {
            System.out.print("\nIngrese el SKU del producto (o 'fin' para terminar): ");
            String sku = sc.nextLine();

            if (sku.equalsIgnoreCase("fin")) {
                agregarMas = false;
                break;
            }

            Producto producto = null;
            for (String cat : DataUtil.getCatalogo().keySet()) {
                for (Producto p : DataUtil.obtenerProductosPorCategoria(cat)) {
                    if (p.getSku().equalsIgnoreCase(sku)) {
                        producto = p;
                        break;
                    }
                }
            }

            if (producto != null) {
                System.out.print("Cantidad: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                builder.agregarProducto(producto, cantidad);
                System.out.println("Producto agregado.");
            } else {
                System.out.println("SKU no encontrado.");
            }
        }

        System.out.println("\n¿Desea envío o recogida en tienda?");
        System.out.println("1. Envío");
        System.out.println("2. Recogida en tienda");
        int opEntrega = Integer.parseInt(sc.nextLine());

        if (opEntrega == 1) {
            System.out.print("Dirección de envío: ");
            builder.direccion(sc.nextLine());
            System.out.print("Notas especiales (opcional): ");
            String notas = sc.nextLine();
            if (!notas.isEmpty()) builder.notas(notas);
        }

        System.out.print("\nIngrese código de descuento (o Enter para omitir): ");
        String codDesc = sc.nextLine();
        double descuentoAplicado = 0.0;
        if (!codDesc.isEmpty()) {
            Double desc = DataUtil.obtenerDescuento(codDesc);
            if (desc > 0) {
                builder.descuento(codDesc);
                descuentoAplicado = desc;
                System.out.println("Descuento aplicado: " + (int)(desc * 100) + "%");
            } else {
                System.out.println("Código inválido.");
            }
        }

        Pedido pedido = builder.construir();

        // Pagos
        boolean pagoExitoso = false;
        IMetodoPago metodoPago = null;
        while (!pagoExitoso) {
            System.out.println("\n=== Métodos de Pago ===");
            System.out.println("1. Tarjeta de Crédito");
            System.out.println("2. PSE");
            int opPago = Integer.parseInt(sc.nextLine());

            if (opPago == 1) {
                System.out.print("Número de tarjeta: ");
                String numTarjeta = sc.nextLine();
                System.out.print("Clave 4 dígitos: ");
                String clave = sc.nextLine();

                if (cliente.validarTarjeta(numTarjeta, clave)) {
                    FactoryPagos fabrica = new FactoryPagoTarjeta();
                    metodoPago = fabrica.crearMetodoPago(numTarjeta, clave); // ✅ Corregido
                    pagoExitoso = metodoPago.procesarPago(pedido.calcularTotal());
                } else {
                    System.out.println("Tarjeta o clave inválida.");
                }
            } else if (opPago == 2) {
                System.out.print("Usuario PSE: ");
                String usuario = sc.nextLine();
                System.out.print("Clave PSE: ");
                String clave = sc.nextLine();

                System.out.println("Entidad PSE: 1. Nequi  2. Davivienda");
                int opEntidad = Integer.parseInt(sc.nextLine());

                if (opEntidad == 1) {
                    metodoPago = new FactoryPagoNequi().crearMetodoPago(usuario, clave);
                } else if (opEntidad == 2) {
                    metodoPago = new FactoryPagoDavivienda().crearMetodoPago(usuario, clave);
                }

                if (metodoPago != null) {
                    pagoExitoso = metodoPago.procesarPago(pedido.calcularTotal());
                } else {
                    System.out.println("Credenciales PSE inválidas.");
                }
            }
            if (!pagoExitoso) {
                System.out.println("Pago Cancelado. Intente nuevamente.");
            }
        }
        System.out.println("Pago aprobado.");

        //Envio
        double costoEnvio = 0.0;
        if (pedido.getDireccion() != null && !pedido.getDireccion().isEmpty()) {
            System.out.println("Tipo de envío: 1. Estándar ($7.000)  2. Express ($15.000)");
            int opEnvio = Integer.parseInt(sc.nextLine());
            if (opEnvio == 1) costoEnvio = 7000;
            else if (opEnvio == 2) costoEnvio = 15000;
            else {
                System.out.println("Opción inválida. Se asigna Estándar.");
                costoEnvio = 7000;
            }
        }

        
        Factura.generarFactura(pedido, descuentoAplicado, costoEnvio);

        //Notificaciones
        System.out.println("\nSeleccione un Medio de notificación: 1. SMS  2. Email  3. WhatsApp");
        int opNotif = Integer.parseInt(sc.nextLine());
        INotificador notificador;
        switch (opNotif) {
            case 1: notificador = new NotificadorSms(); break;
            case 2: notificador = new NotificadorEmail(); break;
            case 3: notificador = new NotificadorWhatsApp(); break;
            default: notificador = new NotificadorEmail();
        }

        String mensaje = (pedido.getDireccion() != null && !pedido.getDireccion().isEmpty())
                ? "Su pedido está en camino."
                : "Su pedido está listo para recoger.";
        notificador.enviarNotificacion("Factura enviada. " + mensaje, cliente.getEmail());

        System.out.println("Notificación enviada. Gracias por comprar en Quindío Fresh.");
        sc.close();
    }
}
