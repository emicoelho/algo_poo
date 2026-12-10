package Ex06;

public class Atleta {

    //Crie uma classe Atleta com os seguintes atributos: nome, modalidade desportiva, altura, peso, país de origem,
    //ranking mundial (inteiro).

    private String nome;
    private String modalidadeDesportiva;
    private double altura;
    private double peso;
    private String paisOrigem;
    private int ranking;

    public Atleta(String nome, String modalidadeDesportiva, double altura, double peso, String paisOrigem, int ranking) {
        this.nome = nome;
        this.modalidadeDesportiva = modalidadeDesportiva;
        this.altura = altura;
        this.peso = peso;
        this.paisOrigem = paisOrigem;
        this.ranking = ranking;
    }

    public String getNome() {
        return nome;
    }
    public String getModalidadeDesportiva() {
        return modalidadeDesportiva;
    }
    public double getAltura() {
        return altura;
    }
    public double getPeso() {
        return peso;
    }
    public String getPaisOrigem() {
        return paisOrigem;
    }
    public int getRanking() {
        return ranking;
    }

    public void exibirDetalhes(){
        System.out.println("Informações do Atleta: ");
        System.out.println("Nome: " + this.nome);
        System.out.println("Modalidade desportiva: " + this.modalidadeDesportiva);
        System.out.println("Altura: " + this.altura + "cm");
        System.out.println("Peso: " + this.peso + "kg");
        System.out.println("País de origem: " + this.paisOrigem);
        System.out.println("Ranking mundial: " + this.ranking);
    }










}
