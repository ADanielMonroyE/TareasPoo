package tarea8;

public class MainPrueba {
    static void main() {

        MensajeEmail mensaje1 = new MensajeEmail("daniel@email","profesor@email","Hola :D");
        mensaje1.MandarMensaje();

        System.out.println("---------------");

        MensajeSms mensaje2 = new MensajeSms("551210"," Amigo fes - 552007 ","Pasa la Tarea");
        mensaje2.MandarMensaje();
    }
}
