package Ex04;

public class Circulo {

    //Escreva um programa onde cria uma classe Círculo com atributos de cor e raio.
    //Desenvolva dois métodos para calcular a área e o perímetro do Circulo (não aceitam parâmetros e tem retorno
    //do resultado).

    //Variáveis de instância
    private String cor;
    private double raio;

    //Construtor
    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    //Métodos de acesso

    public String getCor() {
        return cor;
    }

    public double getRaio() {
        return raio;
    }

    //Métodos
    public double calculoArea(){
        double area = this.raio * this.raio * Math.PI;
        return area;
    }

    public double calculoPerimetro(){
        double perimetro = 2 * Math.PI * this.raio;
        return perimetro;
    }
}
