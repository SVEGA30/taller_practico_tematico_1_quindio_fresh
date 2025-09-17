package quindio_fresh.ModelFactory;

import quindio_fresh.Model.NotificadorEmail;
import quindio_fresh.Services.INotificador;

public class FactoryNotificadorEmail extends FactoryNotificaciones {
    @Override
    public INotificador crearNotificador() {
        return new NotificadorEmail();
    }
}
