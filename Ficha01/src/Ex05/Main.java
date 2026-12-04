package Ex05;

public class Main {

    //Na classe Main:
    //a) Instâncie dois Carros, definindo os seus atributos usando o construtor.
    //b) Invoque o metodo ligar para ambos os carros.

    public static void main(String[] args) {

        Carro carro1 = new Carro("Seat", "Arona", "Preto", 2022);
        Carro carro2 = new Carro("Ford", "Focus", "Preto", 2014);

        carro1.ligar();

        carro2.ligar();
    }






}
