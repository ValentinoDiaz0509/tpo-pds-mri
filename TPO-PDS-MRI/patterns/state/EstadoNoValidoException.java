package patterns.state;

// Excepción para operaciones inválidas en ciertos estados (runtime para no cambiar firmas)
public class EstadoNoValidoException extends RuntimeException {
    public EstadoNoValidoException(String mensaje) {
        super(mensaje);
    }
}
