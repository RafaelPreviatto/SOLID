package dip;

public class Email implements ServicoNotificacao {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}