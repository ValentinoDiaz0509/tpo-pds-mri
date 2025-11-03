package patterns.state;

import model.Partido;
import model.Usuario;

// Estado concreto: Finalizado (State pattern)
public class Finalizado implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        // No es válido aceptar jugadores en partido finalizado
        throw new EstadoNoValidoException("No se pueden aceptar jugadores en un partido finalizado.");
    }

    @Override
    public EstadoPartido manejarCancelacion(Partido partido) {
        System.out.println("[Estado] Finalizado: ya finalizado, no hay cancelación.");
        return this;
    }

    @Override
    public EstadoPartido manejarTiempoTranscurrido(Partido partido) {
        System.out.println("[Estado] Finalizado: tiempo ya transcurrido.");
        return this;
    }
}
