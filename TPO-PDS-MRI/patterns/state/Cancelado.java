package patterns.state;

import model.Partido;
import model.Usuario;

// Estado concreto: Cancelado (State pattern)
public class Cancelado implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        throw new EstadoNoValidoException("No se pueden aceptar jugadores en un partido cancelado.");
    }

    @Override
    public EstadoPartido manejarCancelacion(Partido partido) {
        System.out.println("[Estado] Cancelado: ya está cancelado.");
        return this;
    }

    @Override
    public EstadoPartido manejarTiempoTranscurrido(Partido partido) {
        System.out.println("[Estado] Cancelado: sin cambios.");
        return this;
    }
}
