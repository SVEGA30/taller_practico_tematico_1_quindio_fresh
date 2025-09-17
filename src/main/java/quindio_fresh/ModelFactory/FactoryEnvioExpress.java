package quindio_fresh.ModelFactory;

import quindio_fresh.Model.EnvioExpress;
import quindio_fresh.Services.IServicioEnvio;

public class FactoryEnvioExpress extends FactoryEnvios {
    @Override
    public IServicioEnvio crearServicioEnvio() {
        return new EnvioExpress();
    }
}
