package quindio_fresh.ModelFactory;

import quindio_fresh.Model.NotificadorSms;
import quindio_fresh.Services.INotificador;

public class FactoryNotificadorSms extends FactoryNotificaciones {
    @Override
    public INotificador crearNotificador() {
        return new NotificadorSms();
    }
}
