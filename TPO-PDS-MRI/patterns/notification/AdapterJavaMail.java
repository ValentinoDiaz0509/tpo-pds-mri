package patterns.notification;

import java.util.Properties;

// Adapter que adapta JavaMailClient a IServicioCorreo (Adapter pattern)
public class AdapterJavaMail implements IServicioCorreo {
    private JavaMailClient client;
    private String remitente = "no-reply@ejemplo.com";

    public AdapterJavaMail(Properties props) {
        this.client = new JavaMailClient(props);
    }

    @Override
    public void enviarMail(String destino, String contenido) {
        // traducir el método simple a la llamada compleja del cliente
        String asunto = "Notificación de Partido";
        boolean useTls = Boolean.parseBoolean(client.getProperty("mail.smtp.starttls.enable", "true"));
        int timeout = 5000; // ms
        client.sendRawMail(destino, asunto, contenido, remitente, useTls, timeout);
    }
}
