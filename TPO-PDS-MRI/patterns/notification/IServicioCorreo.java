package patterns.notification;

// Interfaz Target para envío de correos (Adapter pattern)
public interface IServicioCorreo {
    // Método simple usado por la aplicación
    void enviarMail(String destino, String contenido);
}
