package dip;

public class Sistema {

    private ServicoNotificacao servico;

    public Sistema(ServicoNotificacao servico) {
        this.servico = servico;
    }

    public void notificar(String mensagem) {
        servico.enviarMensagem(mensagem);
    }
}