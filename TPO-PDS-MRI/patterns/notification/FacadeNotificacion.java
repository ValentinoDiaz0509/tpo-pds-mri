package patterns.notification;

import model.Usuario;

// Facade que unifica el envío de notificaciones por push y por correo (Facade pattern)
public class FacadeNotificacion {
    private IServicioPush pushService;
    private IServicioCorreo correoService;

    public FacadeNotificacion(IServicioPush pushService, IServicioCorreo correoService) {
        this.pushService = pushService;
        this.correoService = correoService;
    }

    public void enviar(Usuario usuario, String mensaje) {
        // enviar push y correo
        pushService.enviarPush(usuario.getCorreo(), mensaje); // usamos correo como id simplificado
        correoService.enviarMail(usuario.getCorreo(), mensaje);
    }
}
