package patterns.state;

import model.Partido;
import model.Usuario;
import java.time.LocalDateTime;

// Estado concreto: PartidoArmado (State pattern)
public class PartidoArmado implements EstadoPartido {
    @Override
    public EstadoPartido manejarAceptacion(Partido partido, Usuario usuario) {
        partido.agregarJugador(usuario);
        System.out.println("[Estado] Partido armado: se agregó jugador " + usuario.getNombre());
        if (partido.getJugadores().size() >= partido.getJugadoresRequeridos()) {
            return new Confirmado();
        }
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
            System.out.println("[Estado] PartidoArmado: fecha del partido no definida.");
            return this;
        }
        // Si la fecha y hora actual es igual o posterior a la fecha del partido, pasar a Confirmado o EnJuego
        if (!ahora.isBefore(fechaPartido) || ahora.isEqual(fechaPartido)) {
            // Si hay jugadores suficientes, pasar a Confirmado y luego iniciar EnJuego
            if (partido.getJugadores().size() >= partido.getJugadoresRequeridos()) {
                // retornar Confirmado para que el controller decida el cambio
                return new Confirmado();
            } else {
                // No hay suficientes jugadores: permanecer o cancelar
                System.out.println("[Estado] PartidoArmado: no hay jugadores suficientes al iniciar.");
            }
        } else {
            System.out.println("[Estado] PartidoArmado: todavía falta tiempo para el partido.");
        }
        return this;
    }
}
