package patterns.strategy;

// Fabrica para crear estrategias (Factory pattern applied to strategies)
public class FabricaEmparejamiento {
    public static EstrategiaEmparejamiento crearEstrategia(String tipo) {
        if ("nivel".equalsIgnoreCase(tipo)) {
            return new EmparejamientoPorNivel();
        } else if ("cercania".equalsIgnoreCase(tipo)) {
            return new EmparejamientoPorCercania();
        }
        // por defecto
        return new EmparejamientoPorNivel();
    }
}
