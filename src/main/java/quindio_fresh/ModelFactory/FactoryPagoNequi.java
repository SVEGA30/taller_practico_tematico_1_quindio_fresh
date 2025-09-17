package quindio_fresh.ModelFactory;
import quindio_fresh.Model.PagoNequi;
import quindio_fresh.Services.IMetodoPago;

public class FactoryPagoNequi extends FactoryPagos {
    @Override
    public IMetodoPago crearMetodoPago(String usuario, String clave) {
        return new PagoNequi(usuario, clave);
    }
}
