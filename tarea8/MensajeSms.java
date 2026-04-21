package tarea8;

public class MensajeSms implements Notificador{
    private String numeroPersonal;
    private String contacto;
    private String contenidoMensaje;

    public MensajeSms() {
    }

    public MensajeSms(String numeroPersonal, String contacto, String contenidoMensaje) {
        this.numeroPersonal = numeroPersonal;
        this.contacto = contacto;
        this.contenidoMensaje = contenidoMensaje;
    }

    public String getNumeroPersonal() {
        return numeroPersonal;
    }

    public void setNumeroPersonal(String numeroPersonal) {
        this.numeroPersonal = numeroPersonal;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getContenidoMensaje() {
        return contenidoMensaje;
    }

    public void setContenidoMensaje(String contenidoMensaje) {
        this.contenidoMensaje = contenidoMensaje;
    }

    @Override
    public String toString() {
        return "MnesajeSms{" +
                "numeroPersonal='" + numeroPersonal + '\'' +
                ", contacto='" + contacto + '\'' +
                ", contenidoMensaje='" + contenidoMensaje + '\'' +
                '}';
    }


    @Override
    public void MandarMensaje() {
        System.out.println("Tu numero " + numeroPersonal);
        System.out.println("Enviado a: " + contacto);
        System.out.println(contenidoMensaje);
        System.out.println("Enviando....");
    }
}
