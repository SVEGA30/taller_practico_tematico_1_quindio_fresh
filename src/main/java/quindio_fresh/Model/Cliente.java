package quindio_fresh.Model;

import java.util.HashMap;
import java.util.Map;

public class Cliente {
    private String nombre;
    private String email;
    private String telefono;

    // Tarjetas asociadas: numero -> clave
    private Map<String, String> tarjetas = new HashMap<>();

    public Cliente(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void agregarTarjeta(String numero, String clave) {
        tarjetas.put(numero, clave);
    }

    public boolean validarTarjeta(String numero, String clave) {
        return tarjetas.containsKey(numero) && tarjetas.get(numero).equals(clave);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
