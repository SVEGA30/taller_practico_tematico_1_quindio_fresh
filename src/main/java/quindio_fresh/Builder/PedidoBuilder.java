package quindio_fresh.Builder;

import java.util.Date;
import java.util.UUID;

import quindio_fresh.Model.Cliente;
import quindio_fresh.Model.Pedido;
import quindio_fresh.Model.Producto;

public class PedidoBuilder {
    private Pedido pedido;

    // Siempre se necesita un cliente
    public PedidoBuilder(Cliente cliente) {
        String id = UUID.randomUUID().toString(); // genera un identificador único
        this.pedido = new Pedido(id, new Date(), cliente);
    }

    public PedidoBuilder agregarProducto(Producto producto, int cantidad) {
        this.pedido.agregarProducto(producto, cantidad);
        return this;
    }

    public PedidoBuilder direccion(String direccion) {
        this.pedido.setDireccion(direccion);
        return this;
    }

    public PedidoBuilder notas(String notas) {
        this.pedido.setNotas(notas);
        return this;
    }

    public PedidoBuilder descuento(String codigo) {
        this.pedido.setCodigoDescuento(codigo);
        return this;
    }

    public Pedido construir() {
        return this.pedido;
    }
}
