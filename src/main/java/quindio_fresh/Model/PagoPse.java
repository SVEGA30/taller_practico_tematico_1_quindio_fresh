package quindio_fresh.Model;

import quindio_fresh.Services.IMetodoPago;

public class PagoPse implements IMetodoPago {
    private String usuario;
    private String clave;

    public PagoPse(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

   @Override
public boolean procesarPago(double monto) {
    System.out.println("Procesando pago con PSE por $" + monto);
    System.out.println("Usuario: " + usuario + " autenticado correctamente.");
    return true;
 }

}
