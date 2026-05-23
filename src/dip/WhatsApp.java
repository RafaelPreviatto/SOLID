package dip;

public class WhatsApp implements ServicoNotificacao {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}