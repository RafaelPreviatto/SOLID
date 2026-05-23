import dip.*;
import isp.SistemaEntrega;
import isp.SistemaNotificacao;
import isp.SistemaPedido;
import isp.SistemaRelatorio;
import lsp.Bebida;
import lsp.Hamburguer;
import lsp.Pizza;
import lsp.Produto;
import ocp.Pagamento;
import ocp.PagamentoCartao;
import ocp.PagamentoDinheiro;
import ocp.PagamentoPix;
import srp.Pedido;
import srp.PedidoRepository;
import srp.PedidoView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n SISTEMA DELIVERY ");
            System.out.println("1 - Gerenciar Pedido");
            System.out.println("2 - Pagamentos");
            System.out.println("3 - Produtos");
            System.out.println("4 - Sistema");
            System.out.println("5 - Notificações");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {


                case 1:

                    System.out.println("\n SRP ");

                    Pedido pedido = new Pedido(1, "Rafael", 80.0);

                    PedidoRepository repository = new PedidoRepository();
                    PedidoView view = new PedidoView();

                    repository.salvar(pedido);
                    view.exibir(pedido);

                    break;


                case 2:

                    System.out.println("\n OCP ");
                    System.out.println("1 - Cartão");
                    System.out.println("2 - PIX");
                    System.out.println("3 - Dinheiro");

                    int pagamentoOpcao = sc.nextInt();

                    Pagamento pagamento;

                    switch (pagamentoOpcao) {

                        case 1:
                            pagamento = new PagamentoCartao();
                            pagamento.pagar(100);
                            break;

                        case 2:
                            pagamento = new PagamentoPix();
                            pagamento.pagar(100);
                            break;

                        case 3:
                            pagamento = new PagamentoDinheiro();
                            pagamento.pagar(100);
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }

                    break;


                case 3:

                    System.out.println("\n LSP ");

                    Produto produto1 = new Pizza("Pizza Calabresa", 60);
                    Produto produto2 = new Hamburguer("X-Burguer", 25);
                    Produto produto3 = new Bebida("Refrigerante", 8);

                    produto1.exibirProduto();
                    produto2.exibirProduto();
                    produto3.exibirProduto();

                    break;


                case 4:

                    System.out.println("\n ISP ");

                    SistemaPedido sistemaPedido = new SistemaPedido();
                    SistemaEntrega sistemaEntrega = new SistemaEntrega();
                    SistemaRelatorio sistemaRelatorio = new SistemaRelatorio();
                    SistemaNotificacao sistemaNotificacao = new SistemaNotificacao();

                    sistemaPedido.gerenciarPedido();
                    sistemaEntrega.gerenciarEntrega();
                    sistemaRelatorio.gerarRelatorio();
                    sistemaNotificacao.enviarNotificacao();

                    break;


                case 5:

                    System.out.println("\n DIP ");
                    System.out.println("1 - Email");
                    System.out.println("2 - SMS");
                    System.out.println("3 - WhatsApp");

                    int notificacaoOpcao = sc.nextInt();

                    ServicoNotificacao servico;

                    switch (notificacaoOpcao) {

                        case 1:

                            servico = new Email();
                            Sistema sistema1 = new Sistema(servico);
                            sistema1.notificar("Pedido confirmado!");
                            break;

                        case 2:

                            servico = new SMS();
                            Sistema sistema2 = new Sistema(servico);
                            sistema2.notificar("Pedido saiu para entrega!");
                            break;

                        case 3:

                            servico = new WhatsApp();
                            Sistema sistema3 = new Sistema(servico);
                            sistema3.notificar("Pedido entregue!");
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }

                    break;

                case 0:

                    System.out.println("Encerrando sistema...");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}