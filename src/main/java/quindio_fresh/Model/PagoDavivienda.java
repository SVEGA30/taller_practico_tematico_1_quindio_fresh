package quindio_fresh.Model;

import quindio_fresh.Services.IMetodoPago;

public class PagoDavivienda implements IMetodoPago {
    private String usuario;
    private String clave;

    public PagoDavivienda(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Davivienda PSE para usuario " 
                           + usuario + " por $" + monto);
        // Simulación: siempre exitoso
        return true;
    }
}
