package quindio_fresh.ModelFactory;

import quindio_fresh.Model.PagoPse;
import quindio_fresh.Services.IMetodoPago;

public class FactoryPagoPse extends FactoryPagos {
    @Override
    public IMetodoPago crearMetodoPago(String usuario, String clave) {
        return new PagoPse(usuario, clave);
    }
}
