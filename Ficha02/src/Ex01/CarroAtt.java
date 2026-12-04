package Ex01;

public class CarroAtt {

    //Atualize a classe Carro (pode copiar a classe da Ficha Prática 01) e acrescente os seeguintes atributos: potência,
    //cilindrada, tipoCombustivel, consumoLitros100Km.
    //TipoCombustivel deve ser uma enumeração com os seguintes valores: GASOLINA, DIESEL, GPL.
    //Altere o metodo ligar para que imprima uma mensagem de acordo com a idade, potência e tipo de combustível
    //do carro. Tenha em consideração o seguintes esquema:


    //Variáveis de instância
    private String marca;
    private String modelo;
    private String cor;
    private int ano;
    private int potencia;
    private int cilindrada;
    private int consumoLitros100Km;
    private TipoCombustivel combustivel;

    //Construtor
    public CarroAtt(String marca, String modelo, String cor, int ano, int potencia, int cilindrada, int consumoLitros100Km, TipoCombustivel combustivel) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.consumoLitros100Km = consumoLitros100Km;
        this.combustivel = combustivel;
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
    public int getPotencia() {
        return potencia;
    }
    public int getCilindrada() {
        return cilindrada;
    }
    public int getConsumoLitros100Km() {
        return consumoLitros100Km;
    }
    public TipoCombustivel getCombustivel() {
        return combustivel;
    }

    //Metodos
    public void exibirDetalhes(){
        System.out.println("Detalhes do carro: ");
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Ano: " + this.ano);
        System.out.println("Potência: " + this.potencia);
        System.out.println("Cilindrada: " + this.cilindrada);
        System.out.println("Consumo de litros 100Km: " + this.consumoLitros100Km);
        System.out.println("Tipo de combustível: " + this.combustivel);
    }

    public int idade(){
        return 2026 - this.ano;
    }

    public void ligar(){
        if (idade() > 30){

            switch (this.combustivel){
                case DIESEL:
                    System.out.println("Deita um pouco de fumo... Custa a pegar... O carro está ligado!");
                    System.out.println("Vrum-vrum-vrum");
                    break;

                case GPL, GASOLINA:
                    System.out.println("Custa a pegar... O carro está ligado!");
                    System.out.println("Vrum-vrum-vrum");
                    break;

            }
        }else {

            if (this.potencia < 250){
                System.out.println("O carro está ligado!");
                System.out.println("Vruummmmmmmmmmm");
            }else {
                System.out.println("O carro está ligado!");
                System.out.println("VRUUMMMMMMMMMM");
            }
        }
    }


    //Crie um metodo corrida que recebe um adversário por parâmetro e retorna o Carro vencedor. O vencedor é o
    //carro com mais potência (caso seja a mesma o fator de desempate é a cilindrada (o maior ganha), caso
    //contrário o fator de desempate é a idade (o mais recente ganha), caso contrário temos empate e retorna null

    public CarroAtt corrida (CarroAtt adversario) {

        if (this.potencia > adversario.potencia) {
            //Ganha o this por potência
            return this;
        } else if (this.potencia < adversario.potencia) {
            //Ganha o adversário por potência
            return adversario;
        } else {
            //Empate de potência
            if (this.cilindrada > adversario.cilindrada) {
                //Ganha o this por cilindrada
                return this;
            } else if (this.cilindrada < adversario.cilindrada) {
                //Ganha o adversário por cilindrada
                return adversario;
            } else {
                //Empate de cilindrada
                if (this.ano > adversario.ano) {
                    //Ganha o this por ano
                    return this;
                } else if (this.ano < adversario.ano) {
                    //Ganha o adversário por ano
                    return adversario;
                } else {
                    //Empate total
                    return null;
                }
            }
        }
    }

    public void consumo (){
        System.out.println("Consumo em 65Km: " + 65 * this.consumoLitros100Km / 100);
    }


































}
