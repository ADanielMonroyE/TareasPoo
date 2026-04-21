package tarea8;

public class MensajeEmail implements Notificador{
    private String correoEnunciatario;
    private String correoDestinatario;
    private String Mensaje;

    public MensajeEmail() {
    }

    public MensajeEmail(String correoEnunciatario, String correoDestinatario, String mensaje) {
        this.correoEnunciatario = correoEnunciatario;
        this.correoDestinatario = correoDestinatario;
        Mensaje = mensaje;
    }

    public String getCorreoEnunciatario() {
        return correoEnunciatario;
    }

    public void setCorreoEnunciatario(String correoEnunciatario) {
        this.correoEnunciatario = correoEnunciatario;
    }

    public String getCorreoDestinatario() {
        return correoDestinatario;
    }

    public void setCorreoDestinatario(String correoDestinatario) {
        this.correoDestinatario = correoDestinatario;
    }

    public String getMensaje() {
        return Mensaje;
    }

    public void setMensaje(String mensaje) {
        Mensaje = mensaje;
    }

  @Override
    public String toString() {
        return "MensajeEmail{" +
                "correoEnunciatario='" + correoEnunciatario + '\'' +
                ", CorreoDestinatario='" + correoDestinatario + '\'' +
                ", Mensaje='" + Mensaje + '\'' +
                '}';
    }


    @Override
    public void MandarMensaje() {
        System.out.println("Enviando Email de:" + correoEnunciatario);
        System.out.println("para:" + correoDestinatario);
        System.out.println("Mensaje:" + Mensaje);
        System.out.println("Enviando...");

    }
}
