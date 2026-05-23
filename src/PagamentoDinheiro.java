class PagamentoDinheiro implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento em dinheiro: R$ " + valor);
    }
}