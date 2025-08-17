class Carro {
    String modelo;
    Double velocidade;
    String cor;
    Integer ano;

    Carro(String modelo, String cor, Integer ano, Double velocidade) {
        this.modelo = modelo;
        this.velocidade = velocidade;
        this.ano = ano;
        this.cor = cor;
    }

    void acelerar() {
        if (velocidade >= 0) {
            velocidade += 1;
            System.out.println("acelerando para "+ velocidade + "km/h");
        }else{
                System.out.println("O carro esta desligado. Ligue-o primeiro.");
            }
    }

    void frear() {
        if (velocidade > 0){
            velocidade -= 10;
        }
        if (velocidade < 0){
            velocidade = 0.0;
            System.out.println("esta reduzindo para " + velocidade + "km/h");
        }
        
        else{
            System.out.println("O carro esta parado.");
        }

    }
    
}
