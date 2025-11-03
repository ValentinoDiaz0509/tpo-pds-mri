package patterns.notification;

// Implementación simple de IServicioPush para simulación
public class SimulatedPushService implements IServicioPush {
    @Override
    public void enviarPush(String usuarioId, String mensaje) {
        System.out.println("[Push] Enviando push a " + usuarioId + ": " + mensaje);
    }
}
