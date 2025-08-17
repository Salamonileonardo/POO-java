class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    private String categoria;

    Produto(String nome, double preco, int quantidade, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    String getNome() {
        return nome;
    }

    double getPreco() {
        return preco;
    }

    int getQuantidade() {
        return quantidade;
    }

    String getCategoria() {
        return categoria;
    }

    void setNome(String nome) {
        this.nome = nome;
    }

    void setPreco(double preco) {
        this.preco = preco;
    }

    void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Categoria: " + categoria);
    }
}
