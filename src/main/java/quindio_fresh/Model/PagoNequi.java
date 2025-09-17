package quindio_fresh.Model;

import quindio_fresh.Services.IMetodoPago;

public class PagoNequi implements IMetodoPago {
    private String usuario;
    private String clave;

    public PagoNequi(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Nequi PSE para usuario " 
                           + usuario + " por $" + monto);
        // Simulación: siempre exitoso
        return true;
    }
}
