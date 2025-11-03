package patterns.strategy;

import model.Partido;
import model.Usuario;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Estrategia concreta: EmparejamientoPorCercania (Strategy pattern)
public class EmparejamientoPorCercania implements EstrategiaEmparejamiento {
    @Override
    public List<Usuario> buscarJugadores(Partido partido, List<Usuario> candidatos) {
        // Simulación: ordena por distancia respecto al primer jugador del partido
        List<Usuario> seleccion = new ArrayList<>(candidatos);
        if (partido.getJugadores().isEmpty()) return seleccion;
        Usuario referencia = partido.getJugadores().get(0);
        seleccion.sort(Comparator.comparingDouble(u -> distancia(u.getLat(), u.getLon(), referencia.getLat(), referencia.getLon())));
        return seleccion;
    }

    private double distancia(double lat1, double lon1, double lat2, double lon2) {
        double dx = lat1 - lat2;
        double dy = lon1 - lon2;
        return Math.sqrt(dx*dx + dy*dy);
    }
}
