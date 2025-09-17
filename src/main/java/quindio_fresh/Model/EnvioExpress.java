package quindio_fresh.Model;

import quindio_fresh.Services.IServicioEnvio;

public class EnvioExpress implements IServicioEnvio {
    private static final double COSTO = 15000;

    @Override
    public double calcularCosto() {
        return COSTO;
    }

    @Override
    public boolean realizarEnvio() {
        System.out.println("Envío express en camino.");
        return true;
    }
}
