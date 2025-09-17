package quindio_fresh.Model;

import quindio_fresh.Services.IMetodoPago;

public class PagoTarjeta implements IMetodoPago {
    private String numeroTarjeta;
    private String clave;

    public PagoTarjeta(String numeroTarjeta, String clave) {
        this.numeroTarjeta = numeroTarjeta;
        this.clave = clave;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta " + numeroTarjeta + " por $" + monto);
        return true;
    }
}
