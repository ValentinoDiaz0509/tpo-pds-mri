package patterns.notification;

import java.util.Properties;

// Adaptee simulado que representa la librería JavaMail (Adapter pattern - Adaptee)
public class JavaMailClient {
    private Properties props;

    public JavaMailClient(Properties props) {
        this.props = props;
    }

    // Método complejo que simula comportamiento de una librería externa
    public void sendRawMail(String destinatario, String subject, String body, String from, boolean useTls, int timeoutMs) {
        // Simulación de operaciones complejas: autenticación, conexión, construcción MIME, envio
        System.out.println("[JavaMailClient] Inicializando conexión con host=" + props.getProperty("mail.smtp.host") + ", port=" + props.getProperty("mail.smtp.port"));
        if (useTls) System.out.println("[JavaMailClient] Usando TLS");
        System.out.println("[JavaMailClient] Timeout=" + timeoutMs + "ms");
        System.out.println("[JavaMailClient] Construyendo mensaje MIME para: " + destinatario);
        // Simular retraso
        try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        System.out.println("[JavaMailClient] Enviado correo de '" + from + "' a '" + destinatario + "' - Asunto: '" + subject + "' - Cuerpo: '" + body + "'");
    }

    // Método público para permitir al Adapter consultar propiedades necesarias
    public String getProperty(String key, String defaultValue) {
        if (props == null) return defaultValue;
        return props.getProperty(key, defaultValue);
    }
}
