package Ex04;

public class Main {

    //Na classe Main:
    //a) Instâncie dois Círculos, definindo os seus atributos usando o construtor.
    //b) Imprima na consola o perímetro e a área do maior círculo.

    public static void main(String[] args) {

        Circulo c1 = new Circulo("Roxo", 10);
        Circulo c2 = new Circulo("Verde", 15);

        System.out.println("Cálculo da área: " + c1.calculoArea());
        System.out.println("Cálculo do perímetro: " + c1.calculoPerimetro());

        System.out.println("Cálculo da área: " + c2.calculoArea());
        System.out.println("Cálculo do perímetro: " + c2.calculoPerimetro());

        if (c1.getRaio() < c2.getRaio()){
            System.out.println("O círculo é: " + c2.getCor());
            System.out.println("Perímetro : " + c2.calculoPerimetro());
            System.out.println("Área: " + c2.calculoArea());
        }else {
            System.out.println("O círculo é: " + c1.getCor());
            System.out.println("Perímetro : " + c1.calculoPerimetro());
            System.out.println("Área: " + c1.calculoArea());
        }

    }

}
