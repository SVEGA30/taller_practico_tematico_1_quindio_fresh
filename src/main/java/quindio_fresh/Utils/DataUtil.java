package quindio_fresh.Utils;

import java.util.*;
import quindio_fresh.Model.Cliente;
import quindio_fresh.Model.Producto;


public class DataUtil {

    private static List<Cliente> clientes = new ArrayList<>();

    static {
        // Cliente 1
        Cliente juan = new Cliente("Juan López", "juan@mail.com", "3001112233");
        juan.agregarTarjeta("1111222233334444", "1234");

        // Cliente 2
        Cliente maria = new Cliente("María Gómez", "maria", "123");
        maria.agregarTarjeta("555", "4321");

        // Cliente 3
        Cliente pedro = new Cliente("Pedro Ruiz", "pedro@mail.com", "3003334455");
        pedro.agregarTarjeta("9999000011112222", "0000");

        clientes.add(juan);
        clientes.add(maria);
        clientes.add(pedro);
    }

    public static List<Cliente> getClientes() {
        return clientes;
    }

    public static Cliente buscarClientePorEmail(String email) {
        return clientes.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public static void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    //Descuentos
    private static Map<String, Double> descuentos = new HashMap<>();

    static {
        descuentos.put("PRIMERA", 0.20); // 20% primera compra
        descuentos.put("MAYOR100K", 0.15); // 15% si supera 100.000
    }

    public static Map<String, Double> getDescuentos() {
        return descuentos;
    }

    public static Double obtenerDescuento(String codigo) {
        return descuentos.getOrDefault(codigo.toUpperCase(), 0.0);
    }

    // Categorías
    private static Map<String, List<Producto>> catalogo = new HashMap<>();

    static {
        // Frutas
        List<Producto> frutas = new ArrayList<>();
        frutas.add(new Producto("F001", "Manzana", 2000));
        frutas.add(new Producto("F002", "Banano", 1500));
        frutas.add(new Producto("F003", "Naranja", 1800));

        // Verduras
        List<Producto> verduras = new ArrayList<>();
        verduras.add(new Producto("V001", "Tomate", 2500));
        verduras.add(new Producto("V002", "Lechuga", 1200));
        verduras.add(new Producto("V003", "Cebolla", 1800));

        // Granos
        List<Producto> granos = new ArrayList<>();
        granos.add(new Producto("G001", "Fríjol", 4500));
        granos.add(new Producto("G002", "Arroz", 3000));
        granos.add(new Producto("G003", "Lenteja", 4000));

        // Carnes
        List<Producto> carnes = new ArrayList<>();
        carnes.add(new Producto("C001", "Carne Res", 18000));
        carnes.add(new Producto("C002", "Pollo", 12000));
        carnes.add(new Producto("C003", "Cerdo", 15000));

        // Cafés
        List<Producto> cafes = new ArrayList<>();
        cafes.add(new Producto("CA001", "Café Quindío", 15000));
        cafes.add(new Producto("CA002", "Café Orgánico", 20000));
        cafes.add(new Producto("CA003", "Café Especial", 25000));

        // Agregar al catálogo
        catalogo.put("Frutas", frutas);
        catalogo.put("Verduras", verduras);
        catalogo.put("Granos", granos);
        catalogo.put("Carnes", carnes);
        catalogo.put("Cafés", cafes);
    }

    public static Map<String, List<Producto>> getCatalogo() {
        return catalogo;
    }

    public static List<Producto> obtenerProductosPorCategoria(String categoria) {
        return catalogo.getOrDefault(categoria, new ArrayList<>());
    }
}
