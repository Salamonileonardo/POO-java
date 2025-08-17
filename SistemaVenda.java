import java.util.ArrayList;
import java.util.List;

class Produto {
    private String nome;
    private double preco;

    Produto(String nome, double preco, int i, String string) {
        this.nome = nome;
        this.preco = preco;
    }

    String getNome() {
        return nome;
    }

    double getPreco() {
        return preco;
    }

    public void exibirInfo() {
        throw new UnsupportedOperationException("Unimplemented method 'exibirInfo'");
    }
}

class Cliente {
    private String nome;

    Cliente(String nome) {
        this.nome = nome;
    }

    String getNome() {
        return nome;
    }
}

class Venda {
    private Cliente cliente;
    private List<Produto> produtos;

    Venda(Cliente cliente) {
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
    }

    void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    double calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    Cliente getCliente() {
        return cliente;
    }

    List<Produto> getProdutos() {
        return produtos;
    }
}

class Pagamento {
    private double valorTotal;

    Pagamento(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    void pagarAVista() {
        double desconto = valorTotal * 0.10;
        double valorFinal = valorTotal - desconto;
        System.out.println("Pagamento à vista: R$ " + String.format("%.2f", valorFinal) +
        " (desconto de R$ " + String.format("%.2f", desconto) + ")");
    }

    void pagarParcelado(int parcelas) {
        double taxaJuros = 0.02;
        double valorFinal = valorTotal * (1 + taxaJuros * parcelas);
        double valorParcela = valorFinal / parcelas;

        System.out.println("Pagamento parcelado em " + parcelas + "x de R$ " +
        String.format("%.2f", valorParcela));
        System.out.println("Valor final com juros: R$ " + String.format("%.2f", valorFinal));
    }
}

class SistemaVenda {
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
