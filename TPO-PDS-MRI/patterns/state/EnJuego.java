package patterns.state;

import model.Partido;
import model.Usuario;

// Estado concreto: EnJuego (State pattern)
public class EnJuego implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        System.out.println("[Estado] EnJuego: no se permiten nuevas adhesiones durante el juego.");
        return this;
    }

    @Override
    public EstadoPartido manejarCancelacion(Partido partido) {
        return new Cancelado();
    }

    @Override
    public EstadoPartido manejarTiempoTranscurrido(Partido partido) {
        // Cuando termina el tiempo
        return new Finalizado();
    }
}
