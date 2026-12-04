package Ex02;

public class Edificio {

    //Escreva um programa onde cria uma classe Edifício com atributos de nome, rua, cidade, cor da fachada,
    //número de andares e garagem (boolean: true se tem garagem ou false se não tem garagem).
    //Defina os métodos de acesso (getters) para todos os atributos. Defina os métodos de acesso (setters) para a cor
    //da fachada.

    private String nome;
    private String rua;
    private String cidade;
    private String corFachada;
    private int andares;
    private boolean garagem;

    //Classe
    public Edificio(String nome, String rua, String cidade, String corFachada, int andares, boolean garagem){
        this.nome = nome;
        this.rua = rua;
        this.cidade = cidade;
        this.corFachada = corFachada;
        this.andares = andares;
        this.garagem = garagem;
    }

    //Metodos de acesso (getters)
    public String getNome(){return nome;}
    public String getRua(){return rua;}
    public String getCidade(){return cidade;}
    public String getCorFachada(){return corFachada;}
    public int getAndares(){return andares;}
    public boolean isGaragem(){return garagem;}

    //Metodos de acesso (setters)
    public void setCorFachada(String corFachada) {
        this.corFachada = corFachada;
    }
}
