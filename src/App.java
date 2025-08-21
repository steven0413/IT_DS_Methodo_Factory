import Servicios.Canal;
import Servicios.INotificacion;
import Servicios.NotificacionFactory;

public class App {
    public static void main(String[] args) throws Exception {
        
        NotificacionFactory nf=new NotificacionFactory();   

        INotificacion notificacion=nf.crearNotificacion(Canal.WHATSAPP);  

        notificacion.notificar("Hola, este es un mensaje de prueba");
    }
}
