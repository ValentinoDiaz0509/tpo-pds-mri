package patterns.state;

import model.Partido;
import model.Usuario;

// Interfaz EstadoPartido - Patrón State
// Ahora los métodos devuelven el siguiente EstadoPartido, si corresponde.
public interface EstadoPartido {
    EstadoPartido manejarAceptacion(Partido partido, Usuario usuario);
    EstadoPartido manejarCancelacion(Partido partido);
    EstadoPartido manejarTiempoTranscurrido(Partido partido);
}
