class Infoproduto {
    public static void main(String[] args) {
        Produto p1 = new Produto("Camiseta", 50.0, 10, "Roupas");
        Produto p2 = new Produto("Notebook", 3500.0, 5, "Eletrônicos");
        Produto p3 = new Produto("Caneta", 2.5, 100, "Material Escolar");

        p1.exibirInfo();
        System.out.println();
        p2.exibirInfo();
        System.out.println();
        p3.exibirInfo();
    }
}
