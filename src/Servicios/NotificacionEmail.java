package Servicios;

public class NotificacionEmail implements INotificacion {

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando notificación por Email : [" + mensaje + "]");
    }

}
