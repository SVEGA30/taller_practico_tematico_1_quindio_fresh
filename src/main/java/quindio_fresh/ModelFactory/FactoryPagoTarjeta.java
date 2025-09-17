package quindio_fresh.ModelFactory;

import quindio_fresh.Model.PagoTarjeta;
import quindio_fresh.Services.IMetodoPago;

public class FactoryPagoTarjeta extends FactoryPagos {
    @Override
    public IMetodoPago crearMetodoPago(String numeroTarjeta, String clave) {
        return new PagoTarjeta(numeroTarjeta, clave);
    }
}
