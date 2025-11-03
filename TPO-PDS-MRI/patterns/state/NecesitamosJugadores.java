package patterns.state;

import model.Partido;
import model.Usuario;

// Estado concreto: NecesitamosJugadores (State pattern)
public class NecesitamosJugadores implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        // Aplicar la estrategia de emparejamiento (si existe) para verificar si el usuario es elegible
        if (partido.getEstrategia() != null) {
            boolean ok = partido.getEstrategia().buscarJugadores(partido, java.util.Arrays.asList(usuario)).contains(usuario);
            if (!ok) {
                System.out.println("[Estado] Usuario " + usuario.getNombre() + " no cumple el filtro de emparejamiento.");
                return this;
            }
        }

        // Añadir el jugador directamente a la lista interna para evitar recursividad
        partido.anadirJugadorInterno(usuario);
        System.out.println("[Estado] Se agregó jugador: " + usuario.getNombre());
        if (partido.getJugadores().size() >= partido.getJugadoresRequeridos()) {
            return new PartidoArmado();
        }
        return this;
    }

    @Override
    public EstadoPartido manejarCancelacion(Partido partido) {
        return new Cancelado();
    }

    @Override
    public EstadoPartido manejarTiempoTranscurrido(Partido partido) {
        // Si pasa el tiempo y no tenemos jugadores suficientes, mantener el estado o cancelar
        if (partido.getJugadores().isEmpty()) {
            System.out.println("[Estado] Aún no hay jugadores.");
        }
        return this;
    }
}
