package quindio_fresh.Singleton;

import java.util.HashMap;
import java.util.Map;

import quindio_fresh.Model.Producto;

public class CatalogoProductos {
    private static CatalogoProductos instancia;

    private Map<String, Producto> productos;

    private CatalogoProductos() {
        productos = new HashMap<>();
    }

    public static CatalogoProductos getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoProductos();
        }
        return instancia;
    }

    public void registrarProducto(Producto producto) {
        productos.put(producto.getSku(), producto);
    }

    public Producto obtenerProducto(String sku) {
        return productos.get(sku);
    }

    public Map<String, Producto> obtenerTodos() {
        return productos;
    }
}
