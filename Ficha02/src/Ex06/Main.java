package Ex06;

public class Main {

    //a) Instancie 6 Atletas, definindo todos os seus atributos.
    //b) Instancie duas Competições.
    //c) Adicione 2 pessoas
    //d) Adicione e liste os participantes de cada uma das Competições.
    //e) Apresente os atletas da casa das competições.

    public static void main(String[] args) {

        Atleta atleta1 = new Atleta("Ronaldo Fenômeno", "Futebol", 1.8, 85, "Brasil", 1);
        Atleta atleta2 = new Atleta("Ronaldinho Gaúcho", "Futebol", 1.85, 72, "Brasil", 5);
        Atleta atleta3 = new Atleta("Marta", "Futebol", 1.6, 55, "Brasil", 1);
        Atleta atleta4 = new Atleta("Rebecca Andrade", "Ginástica Artística", 1.5, 46, "Brasil", 3);
        Atleta atleta5 = new Atleta("Tom Brady", "Futebol Americano", 1.91, 81,"EUA", 1);
        Atleta atleta6 = new Atleta("Nadja", "Ginástica Artística", 1.48, 42, "URSS", 1);

        System.out.println("----------------------- ATLETAS INSCRITOS -----------------------");

        atleta1.exibirDetalhes();
        System.out.println();
        atleta2.exibirDetalhes();
        System.out.println();
        atleta3.exibirDetalhes();
        System.out.println();
        atleta4.exibirDetalhes();
        System.out.println();
        atleta5.exibirDetalhes();
        System.out.println();
        atleta6.exibirDetalhes();
        System.out.println();

        Competicao competicao1 = new Competicao("Jogos Olímpicos", "URSS", 7);
        Competicao competicao2 = new Competicao("Copa do mundo de Futebol", "Brasil", 10);

        competicao1.inscreverAtleta(atleta4);
        competicao1.inscreverAtleta(atleta6);

        competicao2.inscreverAtleta(atleta1);
        competicao2.inscreverAtleta(atleta2);
        competicao2.inscreverAtleta(atleta3);

        System.out.println("-------------- PARTICIPANTES DOS JOGOS OLÍMPICOS --------------");
        competicao1.listarParticipantes();
        System.out.println();

        System.out.println("-------------- PARTICIPANTES DA COPA DO MUNDO DE FUTEBOL --------------");
        competicao2.listarParticipantes();
        System.out.println();

        System.out.println("-------------- PARTICIPANTES DA COPA DO MUNDO DE FUTEBOL DA URSS --------------");
        competicao1.atletasDaCasa();
        System.out.println();

        System.out.println("-------------- PARTICIPANTES DOS JOGOS OLÍMPICOS DO BRASIL --------------");
        competicao2.atletasDaCasa();
        System.out.println();













    }
}
