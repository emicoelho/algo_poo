package Ex04;

public class Main {

    //a) Instancie 2 Imóveis, definindo todos os seus atributos.
    //b) Apresente as específicações do Imóvel mais caro.

    public static void main(String[] args) {

        Imovel imovel1 = new Imovel("Nossa Senhora do Amparo", 679, "Rio Tinto", Tipo.CASA, Acabamento.USADA, 150.0, 3, 2, 15.0);
        Imovel imovel2 = new Imovel("Sebastião Antônio Mateus", 30, "Criciúma", Tipo.CASA, Acabamento.USADA, 80.0, 2, 1, 10.0);

        System.out.println("*********** DETALHES DOS IMÓVEIS ***********");

        imovel1.exibirDetalhes();

        System.out.println();

        imovel2.exibirDetalhes();

        imovel1.calcularValor();
    }
}
