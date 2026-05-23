package srp;

public class PedidoView {

    public void exibir(Pedido pedido) {
        System.out.println("Pedido Nº: " + pedido.getNumero());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Valor: R$ " + pedido.getValor());
    }
}