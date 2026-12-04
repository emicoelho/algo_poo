package Ex01;

public class Main {

    //a) Instancie 4 carros A B C D (nomes exemplificativos), definindo todos os seus atributos.
    //b) Invoque o metodo ligar para os quatro carros.
    //c) Faça uma corrida entre A e B
    //d) Faça uma corrida entre C e D
    //e) Faça uma corrida entre o vencedor da primeira e o vencedor da segunda corrida.
    //f) Calcule quanto é que o vencedor da corrida final consumiria numa viagem de 65 Km

    public static void main(String[] args) {

        CarroAtt carroA = new CarroAtt("Seat", "Arona", "Preto", 2023, 500, 1200, 13, TipoCombustivel.GASOLINA);

        CarroAtt carroB = new CarroAtt("Ford", "Focus", "Branco", 2016, 150, 600, 5, TipoCombustivel.DIESEL);

        CarroAtt carroC = new CarroAtt("VW", "Gol", "Azul", 1994, 700, 1500, 13, TipoCombustivel.DIESEL);

        CarroAtt carroD = new CarroAtt("Fiat", "Uno", "Amarelo", 1989, 700, 1500, 15, TipoCombustivel.GPL);

        System.out.println("----------Carros------------");
        System.out.println("Carro A ");
        carroA.exibirDetalhes();
        System.out.println("----------Ligação------------");
        carroA.ligar();
        System.out.println("----------Consum em 65Km------------");
        carroA.consumo();

        System.out.println("\n Carro B ");
        carroB.exibirDetalhes();
        System.out.println("----------Ligação------------");
        carroB.ligar();
        System.out.println("----------Consum em 65Km------------");
        carroB.consumo();

        System.out.println("\n Carro C ");
        carroC.exibirDetalhes();
        System.out.println("----------Ligação------------");
        carroC.ligar();
        System.out.println("----------Consum em 65Km------------");
        carroC.consumo();

        System.out.println("\n Carro D ");
        carroD.exibirDetalhes();
        System.out.println("----------Ligação------------");
        carroD.ligar();
        System.out.println("----------Consum em 65Km------------");
        carroD.consumo();

        System.out.println("----------CORRIDAS------------");

        System.out.println("**********VENCEDOR CORRIDA 1************");
        CarroAtt vencedor1 = carroA.corrida(carroB);
        vencedor1.exibirDetalhes();

        System.out.println("**********VENCEDOR CORRIDA 2************");
        CarroAtt vencedor2 = carroC.corrida(carroD);
        vencedor2.exibirDetalhes();

        System.out.println("**********VENCEDOR CORRIDA FINAL************");
        CarroAtt vencedorFinal = vencedor1.corrida(vencedor2);
        vencedorFinal.exibirDetalhes();




    }
}
