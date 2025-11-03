package model;

import patterns.state.EstadoPartido;
import patterns.state.NecesitamosJugadores;
import patterns.strategy.EstrategiaEmparejamiento;
import patterns.strategy.FabricaEmparejamiento;
import patterns.notification.NotificadorPartido;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.time.LocalDateTime;

// Clase de dominio Partido. Utiliza el patrón State para manejar sus estados.
public class Partido {
    private String tipoDeporte;
    private int jugadoresRequeridos;
    private List<Usuario> jugadores;
    private EstadoPartido estadoActual;
    // Composición: Partido contiene y gestiona la instancia de Ubicacion
    private Ubicacion ubicacion; // reemplaza String ubicacion
    private LocalDateTime fechaHora; // nueva propiedad para horario del partido
    private int nivelMinimo = 1;
    private int nivelMaximo = 10;
    private int duracion = 90; // en minutos
    // Estrategia inyectada (Strategy pattern)
    private EstrategiaEmparejamiento estrategia;
    // Notificador asociado para Observer pattern
    private NotificadorPartido notificador;

    public Partido(String tipoDeporte, int jugadoresRequeridos) {
        this.tipoDeporte = tipoDeporte;
        this.jugadoresRequeridos = jugadoresRequeridos;
        this.jugadores = new ArrayList<>();
        // Inicialización de la composición: Ubicacion creada en el constructor
        this.ubicacion = new Ubicacion(0.0, 0.0, "");
        // Estado inicial y estrategia por defecto
        EstadoPartido inicial = new NecesitamosJugadores();
        this.estadoActual = inicial;
        this.estrategia = FabricaEmparejamiento.crearEstrategia("nivel");
    }

    public String getTipoDeporte() {
        return tipoDeporte;
    }

    public int getJugadoresRequeridos() {
        return jugadoresRequeridos;
    }

    public List<Usuario> getJugadores() {
        return jugadores;
    }

    public EstadoPartido getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoPartido estadoActual) {
        this.estadoActual = estadoActual;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getNivelMinimo() {
        return nivelMinimo;
    }

    public void setNivelMinimo(int nivelMinimo) {
        this.nivelMinimo = nivelMinimo;
    }

    public int getNivelMaximo() {
        return nivelMaximo;
    }

    public void setNivelMaximo(int nivelMaximo) {
        this.nivelMaximo = nivelMaximo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    // Getter/Setter para la estrategia (solo la interfaz)
    public EstrategiaEmparejamiento getEstrategia() {
        return estrategia;
    }

    public void setEstrategia(EstrategiaEmparejamiento estrategia) {
        this.estrategia = estrategia;
    }

    // Getter/Setter para el notificador (Observer)
    public NotificadorPartido getNotificador() {
        return notificador;
    }

    public void setNotificador(NotificadorPartido notificador) {
        this.notificador = notificador;
    }

    // Método para cambiar estado (invocado por el controller). Ahora notifica a los suscriptores si hay un notificador asociado.
    public void cambiarEstado(EstadoPartido nuevoEstado) {
        EstadoPartido anterior = this.estadoActual;
        this.estadoActual = nuevoEstado;
        System.out.println("[Partido] Estado cambiado a: " + nuevoEstado.getClass().getSimpleName());
        if (this.notificador != null) {
            String evento = "Estado cambiado de " + (anterior != null ? anterior.getClass().getSimpleName() : "Nulo") + " a " + nuevoEstado.getClass().getSimpleName();
            this.notificador.notificarSuscriptores(this, evento);
        }
    }

    // Método agregarJugador delega al estado actual (punto de entrada que evita lógica de estado en Partido)
    public void agregarJugador(Usuario u) {
        // Delegar la aceptación al estado actual; el controller será responsable de aplicar cambios de estado
        estadoActual.manejarAceptacion(this, u);
        System.out.println("[Partido] agregarJugador delegó a estado. Jugadores actuales: " + jugadores.size());
    }

    // Método interno para que los estados añadan jugadores sin delegar de nuevo al estado (rompe la recursividad)
    public void agregarJugadorInterno(Usuario u) {
        if (u == null) return;
        if (!jugadores.contains(u)) {
            jugadores.add(u);
            System.out.println("[Partido] agregarJugadorInterno: jugador añadido -> " + u.getNombre());
        }
    }

    // Método público solicitado: anadirJugadorInterno (sin tilde) para compatibilidad de nombre en español
    public void anadirJugadorInterno(Usuario u) {
        agregarJugadorInterno(u);
    }

    // Método solicitarCancelacion delega al estado actual
    public void solicitarCancelacion(Usuario u) {
        estadoActual.manejarCancelacion(this);
        System.out.println("[Partido] solicitarCancelacion delegó a estado.");
    }

    public void removerJugador(Usuario u) {
        jugadores.remove(u);
    }

    @Override
    public String toString() {
        return "Partido{" + "tipoDeporte='" + tipoDeporte + '\'' + ", jugadoresRequeridos=" + jugadoresRequeridos + ", fechaHora=" + fechaHora + ", nivelMinimo=" + nivelMinimo + ", nivelMaximo=" + nivelMaximo + ", ubicacion=" + ubicacion + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Partido partido = (Partido) o;
        return Objects.equals(tipoDeporte, partido.tipoDeporte) && Objects.equals(fechaHora, partido.fechaHora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipoDeporte, fechaHora);
    }
}
