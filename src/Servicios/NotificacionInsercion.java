package Servicios;

public class NotificacionInsercion implements INotificacion {

    @Override
    public void notificar(String mensaje) {

        System.out.println("Enviando notificación por Inserción : [" + mensaje + "]");
    }

}
