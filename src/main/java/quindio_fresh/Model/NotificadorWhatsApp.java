package quindio_fresh.Model;

import quindio_fresh.Services.INotificador;

public class NotificadorWhatsApp implements INotificador {
    @Override
    public boolean enviarNotificacion(String mensaje, String destino) {
        System.out.println("Enviando WhatsApp a " + destino + ": " + mensaje);
        return true;
    }
}
