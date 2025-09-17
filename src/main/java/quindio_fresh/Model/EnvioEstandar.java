package quindio_fresh.Model;

import quindio_fresh.Services.IServicioEnvio;

public class EnvioEstandar implements IServicioEnvio {
    private static final double COSTO = 7000;

    @Override
    public double calcularCosto() {
        return COSTO;
    }

    @Override
    public boolean realizarEnvio() {
        System.out.println("Envío estándar en camino.");
        return true;
    }
}
