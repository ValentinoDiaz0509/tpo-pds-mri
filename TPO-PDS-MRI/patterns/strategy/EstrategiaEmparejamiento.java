package patterns.strategy;

import model.Partido;
import model.Usuario;
import java.util.List;

// Interfaz EstrategiaEmparejamiento - Patrón Strategy
public interface EstrategiaEmparejamiento {
    // Partido interactúa solo con este método
    List<Usuario> buscarJugadores(Partido partido, List<Usuario> candidatos);
}
