class Infovenda {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João Silva");
        Produto p1 = new Produto("Camiseta", 50.0, 0, null);
        Produto p2 = new Produto("Calça Jeans", 120.0, 0, null);

        Venda venda = new Venda(cliente);
        venda.adicionarProduto(p1);
        venda.adicionarProduto(p2);

        System.out.println("Cliente: " + venda.getCliente().getNome());
        System.out.println("Produtos comprados:");
        for (Produto p : venda.getProdutos()) {
            System.out.println("- " + p.getNome() + " (R$ " + String.format("%.2f", p.getPreco()) + ")");
        }

        double total = venda.calcularTotal();
        System.out.println("Valor total da compra: R$ " + String.format("%.2f", total));

        Pagamento pagamento = new Pagamento(total);
        pagamento.pagarAVista();
        pagamento.pagarParcelado(3);
    }
}
