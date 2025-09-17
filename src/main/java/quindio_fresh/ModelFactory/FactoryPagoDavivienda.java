package quindio_fresh.ModelFactory;
import quindio_fresh.Model.PagoDavivienda;
import quindio_fresh.Services.IMetodoPago;

public class FactoryPagoDavivienda extends FactoryPagos {
    @Override
    public IMetodoPago crearMetodoPago(String usuario, String clave) {
        return new PagoDavivienda(usuario, clave);
    }
}
