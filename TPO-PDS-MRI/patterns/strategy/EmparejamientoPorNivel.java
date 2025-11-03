package patterns.strategy;

import model.Partido;
import model.Usuario;
import java.util.ArrayList;
import java.util.List;

// Estrategia concreta: EmparejamientoPorNivel (Strategy pattern)
public class EmparejamientoPorNivel implements EstrategiaEmparejamiento {
    private int toleranciaNivel = 2; // opcional

    public EmparejamientoPorNivel() {}

    public EmparejamientoPorNivel(int toleranciaNivel) {
        this.toleranciaNivel = toleranciaNivel;
    }

    @Override
    public List<Usuario> buscarJugadores(Partido partido, List<Usuario> candidatos) {
        List<Usuario> seleccion = new ArrayList<>();
        if (candidatos == null || candidatos.isEmpty()) return seleccion;

        // Obtener rango configurado en el partido
        int min = partido.getNivelMinimo();
        int max = partido.getNivelMaximo();

        // Filtrar por nivel numérico dentro del rango [min, max]
        for (Usuario u : candidatos) {
            int nivel = u.getNivel();
            if (nivel >= min && nivel <= max) {
                seleccion.add(u);
            } else {
                // Si no está en el rango estricto, permitir según tolerancia alrededor del promedio
                // (comportamiento secundario opcional)
                if (!partido.getJugadores().isEmpty()) {
                    int suma = 0;
                    for (Usuario ju : partido.getJugadores()) suma += ju.getNivel();
                    int promedio = suma / partido.getJugadores().size();
                    if (Math.abs(u.getNivel() - promedio) <= toleranciaNivel) {
                        seleccion.add(u);
                    }
                }
            }
        }
        return seleccion;
    }
}
