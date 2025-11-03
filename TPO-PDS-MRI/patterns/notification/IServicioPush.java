package patterns.notification;

// Interfaz simple para servicio Push
public interface IServicioPush {
    void enviarPush(String usuarioId, String mensaje);
}
