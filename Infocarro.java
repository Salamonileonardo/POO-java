public class Infocarro {
     public static void main(String[] args) {
        
     Carro civic = new Carro("Honda Civic", "Preto", 2019, 125.00);

   
    System.out.println(civic.modelo);
    System.out.println(civic.cor);
    System.out.println(civic.ano);
    System.out.println(civic.velocidade);

    
    civic.acelerar();
    civic.frear();
    }

}


