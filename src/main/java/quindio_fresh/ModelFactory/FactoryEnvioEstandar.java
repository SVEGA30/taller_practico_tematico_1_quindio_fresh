package quindio_fresh.ModelFactory;

import quindio_fresh.Model.EnvioEstandar;
import quindio_fresh.Services.IServicioEnvio;

public class FactoryEnvioEstandar extends FactoryEnvios {
    @Override
    public IServicioEnvio crearServicioEnvio() {
        return new EnvioEstandar();
    }
}
