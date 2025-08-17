public class Livro{
    String titulo;
    String autor;
    Integer anoDePublicacao;
    Boolean disponivel;

    Livro(String titulo, String autor, Integer anoDePublicacao){
        this.titulo = titulo;
        this.autor = autor;
        this.anoDePublicacao = anoDePublicacao;
        this.disponivel = true;
    }

    void emprestar(){
        if (disponivel){
            disponivel = false;
            System.out.println("O livro " + titulo + " foi emprestado");
        }else{
            System.out.println("O livro " + titulo + " ja está emprestado" );
            
        }
    }

    void devolver(){
        if(!disponivel){
            disponivel = true;
            System.out.println("O livro " + titulo + " foi devolvido");
        }else{
            System.out.println("O livro " + titulo + " ja está disponivel" );
            
        }
    }

    void exibirInformacoes(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de Publicação: " + anoDePublicacao);
        System.out.println("Disponibilidade: " + (disponivel ? "Disponivel" : "Emprestado"));
        System.out.println("----------------");


    }
}