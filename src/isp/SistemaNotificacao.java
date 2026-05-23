package isp;

public class SistemaNotificacao implements Notificacao {

    @Override
    public void enviarNotificacao() {
        System.out.println("Enviando notificação...");
    }
}