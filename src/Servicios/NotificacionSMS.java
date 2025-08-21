package Servicios;

public class NotificacionSMS implements INotificacion {

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando notificación por SMS : [" + mensaje + "]");
    }

}
