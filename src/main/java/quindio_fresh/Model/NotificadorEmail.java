package quindio_fresh.Model;

import quindio_fresh.Services.INotificador;

public class NotificadorEmail implements INotificador {
    @Override
    public boolean enviarNotificacion(String mensaje, String destino) {
        System.out.println("Enviando Email a " + destino + ": " + mensaje);
        return true;
    }
}
