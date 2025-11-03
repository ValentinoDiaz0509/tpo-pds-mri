package controller;

import model.Partido;
import model.Usuario;
import patterns.notification.NotificadorPartido;
import patterns.state.NecesitamosJugadores;
import patterns.state.EstadoPartido;
import patterns.state.EstadoNoValidoException;

import java.time.LocalDateTime;
import java.util.Properties;

import patterns.notification.FacadeNotificacion;
import patterns.notification.IServicioCorreo;
import patterns.notification.AdapterJavaMail;
import patterns.notification.SimulatedPushService;

// Controlador para la entidad Partido (MVC Controller)
public class PartidoController {
    private NotificadorPartido notificador;

    public PartidoController(NotificadorPartido notificador) {
        this.notificador = notificador;
    }

    public Partido crearPartido(String deporte, int jugadoresRequeridos) {
        Partido p = new Partido(deporte, jugadoresRequeridos);
        EstadoPartido inicial = new NecesitamosJugadores();
        p.setEstadoActual(inicial);
        // set fechaHora por defecto: ahora + 1 minuto para demostración
        p.setFechaHora(LocalDateTime.now().plusMinutes(1));
        // inyectar notificador para que Partido notifique a los suscriptores cuando cambie de estado
        p.setNotificador(notificador);
        return p;
    }

    // Método que procesa la aceptación de jugador usando el estado y aplicando el cambio si el estado retorna otro
    public void aceptarJugador(Partido partido, Usuario usuario) {
        EstadoPartido estadoActual = partido.getEstadoActual();
        EstadoPartido siguiente = estadoActual.manejarAceptacion(partido, usuario);
        if (siguiente != null && siguiente != estadoActual) {
            partido.cambiarEstado(siguiente);
        }
        notificador.suscribir(usuario, partido);
        notificador.notificarSuscriptores(partido, "Jugador aceptado: " + usuario.getNombre());
    }

    public void cancelarPartido(Partido partido) {
        EstadoPartido estadoActual = partido.getEstadoActual();
        EstadoPartido siguiente = estadoActual.manejarCancelacion(partido);
        if (siguiente != null && siguiente != estadoActual) {
            partido.cambiarEstado(siguiente);
        }
        notificador.notificarSuscriptores(partido, "Partido cancelado");
    }

    public void avanzarTiempo(Partido partido) {
        EstadoPartido estadoActual = partido.getEstadoActual();
        EstadoPartido siguiente = estadoActual.manejarTiempoTranscurrido(partido);
        if (siguiente != null && siguiente != estadoActual) {
            partido.cambiarEstado(siguiente);
            notificador.notificarSuscriptores(partido, "Cambio de estado automático a: " + siguiente.getClass().getSimpleName());
        }
    }

    // Nuevo: iniciarFlujoDemo según requisitos
    public void iniciarFlujoDemo() {
        // configurar notificador y facade local (alternativa al que se inyecta)
        Properties p = new Properties();
        IServicioCorreo correo = new AdapterJavaMail(p);
        SimulatedPushService push = new SimulatedPushService();
        FacadeNotificacion facade = new FacadeNotificacion(push, correo);
        // notificador local
        NotificadorPartido localNotificador = new NotificadorPartido(facade);

        // Organizador
        Usuario organizador = new Usuario("Org", "org@ejemplo.com", "Futbol", 8, 0.0, 0.0);

        // Crear partido usando la fábrica de estrategia en el constructor del Partido
        Partido partido = crearPartido("Futbol", 2);
        partido.setNotificador(localNotificador);

        // Jugadores
        Usuario j1 = new Usuario("J1", "j1@ejemplo.com", "Futbol", 6, 0.1, 0.1);
        Usuario j2 = new Usuario("J2", "j2@ejemplo.com", "Futbol", 5, 0.2, 0.2);
        Usuario j3 = new Usuario("J3", "j3@ejemplo.com", "Futbol", 7, 0.3, 0.3);

        // Suscribir algunos jugadores
        localNotificador.suscribir(j1, partido);
        localNotificador.suscribir(j2, partido);

        // Llamar repetidamente a agregarJugador para forzar transición a PartidoArmado
        aceptarJugador(partido, j1);
        aceptarJugador(partido, j2);
        // si falta, agregar más
        aceptarJugador(partido, j3);
    }
}
