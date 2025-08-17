public class Infolivro{

    public static void main(String[] args) {

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro livro2 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954);
        Livro livro3 = new Livro("A Revolução dos Bichos", "George Orwell", 1945);

        livro1.exibirInformacoes();
        livro2.exibirInformacoes();
        livro3.exibirInformacoes();

        livro1.emprestar();
        livro1.exibirInformacoes();

        livro1.emprestar();

        livro1.devolver();
        livro1.exibirInformacoes();
    }
}
