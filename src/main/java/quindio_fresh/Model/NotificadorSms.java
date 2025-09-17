package quindio_fresh.Model;

import quindio_fresh.Services.INotificador;

public class NotificadorSms implements INotificador {
    @Override
    public boolean enviarNotificacion(String mensaje, String destino) {
        System.out.println("Enviando SMS a " + destino + ": " + mensaje);
        return true;
    }
}
