package Servicios;

public class NotificacionWhatsapp implements INotificacion {

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando notificación por WhatsApp: " + mensaje);
    }

}
