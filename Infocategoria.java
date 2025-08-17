public class Infocategoria {
    public static void main(String[] args) {
        
    Categoria categoria1 = new Categoria();
        categoria1.nome = "João Souza Gomes";
        categoria1.id = 001;
        
        System.out.println("Nome: " + categoria1.nome);
        System.out.println("id: " + categoria1.id);
        categoria1.buscar();
        categoria1.verificar();
    }

}
