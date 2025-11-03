package model;

import patterns.notification.NotificadorPartido;
import patterns.notification.FacadeNotificacion;
import java.util.Objects;

// Clase de dominio Usuario. También actúa como Observador (Observer pattern).
public class Usuario {
    private String nombre;
    private String correo;
    private String deporteFavorito;
    // Campos adicionales para estrategias (nivel y ubicación)
    private int nivel; // 1..10
    private double lat;
    private double lon;

    public Usuario(String nombre, String correo, String deporteFavorito) {
        this.nombre = nombre;
        this.correo = correo;
        this.deporteFavorito = deporteFavorito;
        this.nivel = 5;
        this.lat = 0.0;
        this.lon = 0.0;
    }

    public Usuario(String nombre, String correo, String deporteFavorito, int nivel, double lat, double lon) {
        this.nombre = nombre;
        this.correo = correo;
        this.deporteFavorito = deporteFavorito;
        this.nivel = nivel;
        this.lat = lat;
        this.lon = lon;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDeporteFavorito() {
        return deporteFavorito;
    }

    public int getNivel() {
        return nivel;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    // Método Observador: recibe notificaciones del NotificadorPartido (Observer pattern)
    public void update(model.Partido partido, String evento) {
        // En un sistema real, aquí se podría mostrar en UI o loguear.
        System.out.println("[Notificación] Usuario: " + nombre + " - Evento: " + evento + " - Partido: " + partido.getTipoDeporte());
    }

    @Override
    public String toString() {
        return "Usuario{" + "nombre='" + nombre + '\'' + ", correo='" + correo + '\'' + ", deporteFavorito='" + deporteFavorito + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(correo, usuario.correo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(correo);
    }
}
