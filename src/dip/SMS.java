package dip;

public class SMS implements ServicoNotificacao {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}