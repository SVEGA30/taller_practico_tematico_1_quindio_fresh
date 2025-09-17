package quindio_fresh.ModelFactory;

import quindio_fresh.Services.IMetodoPago;

public abstract class FactoryPagos {
    public abstract IMetodoPago crearMetodoPago(String usuario, String clave);
}
