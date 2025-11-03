package controller;

import model.Usuario;

// Controlador mínimo para Usuarios (MVC Controller)
public class UsuarioController {
    public Usuario crearUsuario(String nombre, String correo, String deporteFavorito, int nivel, double lat, double lon) {
        return new Usuario(nombre, correo, deporteFavorito, nivel, lat, lon);
    }
}
