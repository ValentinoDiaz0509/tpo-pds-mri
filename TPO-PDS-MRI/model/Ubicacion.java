package model;

// Clase de dominio Ubicacion. Relación de composición con Partido.
public class Ubicacion {
    private Double latitud;
    private Double longitud;
    private String direccion;

    public Ubicacion(Double latitud, Double longitud, String direccion) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.direccion = direccion;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Ubicacion{" + "latitud=" + latitud + ", longitud=" + longitud + ", direccion='" + direccion + '\'' + '}';
    }
}
