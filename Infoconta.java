public class Infoconta{
    public static void main(String[] args) {
        Conta conta1 = new Conta("12345", "João Silva", 1000.0);
        Conta conta2 = new Conta("67890", "Maria Oliveira", 500.0);

        conta1.exibirSaldo();
        conta2.exibirSaldo();

        conta1.depositar(200);
        conta1.sacar(150);
        conta1.transferir(conta2, 300);

        conta1.exibirSaldo();
        conta2.exibirSaldo();
    }
}
