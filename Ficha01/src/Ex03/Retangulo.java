package Ex03;

public class Retangulo {

    //Escreva um programa onde cria uma classe Retângulo com atributos de cor, largura e altura.
    //Desenvolva dois métodos para calcular a área e o perímetro do Retângulo (não aceitam parâmetros e tem
    //retorno do resultado).

    //Variáveis de instância (atributos)
    private String cor;
    private int largura;
    private int altura;

    //Construtor
    public Retangulo(String cor, int largura, int altura) {
        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }

    // Métodos de acesso (getters e setters
    public String getCor() {
        return cor;
    }
    public int getLargura() {
        return largura;
    }
    public int getAltura() {
        return altura;
    }

    //Métodos "normais"
    public int calcularArea(){
        int area = this.largura * this.altura;
        return area;
    }

    public int calcularPerimetro(){
        int perimetro = this.largura + this.largura + this.altura + this.altura;
        return perimetro;
    }
}
