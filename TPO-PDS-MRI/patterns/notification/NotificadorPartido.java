package patterns.notification;

import model.Partido;
import model.Usuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Sujeto del patrón Observer: Notifica a los usuarios suscritos a un partido
public class NotificadorPartido {
    private Map<Partido, List<Usuario>> suscriptores = new HashMap<>();
    private FacadeNotificacion facade;

    public NotificadorPartido(FacadeNotificacion facade) {
        this.facade = facade;
    }

    public void suscribir(Usuario usuario, Partido partido) {
        suscriptores.computeIfAbsent(partido, k -> new ArrayList<>());
        List<Usuario> lista = suscriptores.get(partido);
        if (!lista.contains(usuario)) lista.add(usuario);
    }

    public void notificarSuscriptores(Partido partido, String evento) {
        List<Usuario> lista = suscriptores.get(partido);
        if (lista == null) return;
        for (Usuario u : lista) {
            // Notificación Observer: invoca update
            u.update(partido, evento);
            // Facade para enviar notificaciones reales
            facade.enviar(u, evento);
        }
    }
}
