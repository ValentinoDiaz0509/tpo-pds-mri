package patterns.state;

import model.Partido;
import model.Usuario;
import java.time.LocalDateTime;

// Estado concreto: Confirmado (State pattern)
public class Confirmado implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        partido.agregarJugador(usuario);
        System.out.println("[Estado] Confirmado: se agregó reemplazo " + usuario.getNombre());
        return this;
    }

    @Override
    public EstadoPartido manejarCancelacion(Partido partido) {
        return new Cancelado();
    }

    @Override
    public EstadoPartido manejarTiempoTranscurrido(Partido partido) {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime fechaPartido = partido.getFechaHora();
        if (fechaPartido == null) {
            System.out.println("[Estado] Confirmado: fecha no definida.");
            return this;
        }
        if (!ahora.isBefore(fechaPartido) || ahora.isEqual(fechaPartido)) {
            System.out.println("[Estado] Confirmado: hora de inicio alcanzada, debe pasar a EnJuego.");
            return new EnJuego();
        } else {
            System.out.println("[Estado] Confirmado: aún falta tiempo para el inicio del partido.");
        }
        return this;
    }
}
