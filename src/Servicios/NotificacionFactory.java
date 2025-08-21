package Servicios;

public class NotificacionFactory {

    Public INotificacion crearNotificacion(Canal canal) {
        
        switch (canal) {
            case SMS:
                return new NotificacionSMS();
            case EMAIL:
                return new NotificacionEmail();
            case INSERTION:
                return new NotificacionInsercion();
            case WHATSAPP:
                return new NotificacionWhatsapp();
            default:
                throw new IllegalArgumentException("Canal no soportado: " + canal);
        }
    }
}
