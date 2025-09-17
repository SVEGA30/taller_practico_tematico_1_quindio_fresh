package quindio_fresh.Model;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import quindio_fresh.Services.IMetodoPago;
import quindio_fresh.Services.IServicioEnvio;
import quindio_fresh.Services.INotificador;

public class Pedido {
    private String id;
    private Date fecha;
    private Cliente cliente;
    private Map<Producto, Integer> productos;
    private String direccion;
    private String notas;
    private String codigoDescuento;
    private String estado;

    // Asociaciones con interfaces
    private IMetodoPago metodoPago;
    private IServicioEnvio servicioEnvio;
    private INotificador notificador;

    public Pedido(String id, Date fecha, Cliente cliente) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.productos = new HashMap<>();
    }

    // Métodos
    public void agregarProducto(Producto producto, int cantidad) {
        productos.put(producto, productos.getOrDefault(producto, 0) + cantidad);
    }

    public double calcularTotal() {
        double total = 0;
        for (Map.Entry<Producto, Integer> entry : productos.entrySet()) {
            total += entry.getKey().getPrecio() * entry.getValue();
        }
        return total;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Map<Producto, Integer> getProductos() {
        return productos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public String getCodigoDescuento() {
        return codigoDescuento;
    }

    public void setCodigoDescuento(String codigoDescuento) {
        this.codigoDescuento = codigoDescuento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public IMetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(IMetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public IServicioEnvio getServicioEnvio() {
        return servicioEnvio;
    }

    public void setServicioEnvio(IServicioEnvio servicioEnvio) {
        this.servicioEnvio = servicioEnvio;
    }

    public INotificador getNotificador() {
        return notificador;
    }

    public void setNotificador(INotificador notificador) {
        this.notificador = notificador;
    }
}
