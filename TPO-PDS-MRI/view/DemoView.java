package view;

import controller.PartidoController;
import controller.UsuarioController;
import model.Partido;
import model.Usuario;
import patterns.notification.AdapterJavaMail;
import patterns.notification.FacadeNotificacion;
import patterns.notification.NotificadorPartido;
import patterns.notification.SimulatedPushService;
import patterns.notification.IServicioCorreo;
import patterns.strategy.EstrategiaEmparejamiento;
import patterns.strategy.FabricaEmparejamiento;

import java.util.Arrays;
import java.util.List;
import java.util.Properties;

// Clase de demostración que actúa como Vista / punto de entrada (MVC View)
public class DemoView {
    public static void main(String[] args) {
        // Configuración mínima de JavaMail (simulada) - properties
        Properties mailProps = new Properties();
        mailProps.put("mail.smtp.host", "smtp.ejemplo.com");
        mailProps.put("mail.smtp.port", "587");

        IServicioCorreo adapterCorreo = new AdapterJavaMail(mailProps);
        SimulatedPushService pushService = new SimulatedPushService();
        FacadeNotificacion facade = new FacadeNotificacion(pushService, adapterCorreo);

        NotificadorPartido notificador = new NotificadorPartido(facade);

        UsuarioController uc = new UsuarioController();
        Usuario u1 = uc.crearUsuario("Ana", "ana@ejemplo.com", "Futbol", 6, 10.0, 10.0);
        Usuario u2 = uc.crearUsuario("Beto", "beto@ejemplo.com", "Futbol", 5, 10.5, 10.1);
        Usuario u3 = uc.crearUsuario("Carla", "carla@ejemplo.com", "Futbol", 7, 9.9, 10.2);

        PartidoController pc = new PartidoController(notificador);
        Partido partido = pc.crearPartido("Futbol", 2);

        // Emparejamiento usando Fabrica (Factory + Strategy)
        EstrategiaEmparejamiento estrategia = FabricaEmparejamiento.crearEstrategia("nivel");
        partido.setEstrategia(estrategia); // inyectar estrategia en Partido (solo la interfaz)

        List<Usuario> candidatos = Arrays.asList(u1, u2, u3);
        List<Usuario> seleccion = partido.getEstrategia().buscarJugadores(partido, candidatos);

        System.out.println("Candidatos seleccionados por estrategia: " + seleccion);

        // Aceptar jugadores y ver transiciones de estado y notificaciones
        pc.aceptarJugador(partido, u1);
        pc.aceptarJugador(partido, u2);

        // Avanzar tiempo para cambiar a EnJuego
        pc.avanzarTiempo(partido);

        // Avanzar tiempo para finalizar
        pc.avanzarTiempo(partido);

        // Cancelar (ejemplo)
        pc.cancelarPartido(partido);
    }
}
