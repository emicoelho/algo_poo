package Ex05;

public class Carro {

    //Crie uma classe chamada Carro com os seguintes atributos: marca, modelo, cor e ano de fabrico.
    //Crie um metodo na classe Carro chamado ligar que imprime a mensagem "O {marca} {modelo} {cor} está
    //ligado…". Por exemplo: “O Mercedes A250e branco está ligado…”

    //Variáveis de instância
    private String marca;
    private String modelo;
    private String cor;
    private int ano;

    //Construtor
    public Carro(String marca, String modelo, String cor, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    //Métodos de acesso
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public String getCor() {
        return cor;
    }
    public int getAno() {
        return ano;
    }

    //Metodos
    public void ligar(){
        System.out.println("O " + this.marca + " " + this.modelo + " " + this.cor + " " + this.ano +  " está ligado. ");
    }







}
