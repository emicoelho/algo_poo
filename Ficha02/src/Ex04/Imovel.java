package Ex04;

public class Imovel {

    //Crie uma classe Imovel com os seguintes atributos: rua, número da porta, cidade, tipo (APARTAMENTO, CASA,
    //MANSAO), acabamento (PARA_RESTAURO, USADA, NOVA, NOVA_COM_ALTO_ACABAMENTO), área total,
    //número de quartos, número de casas de banho, área da piscina.

    //Crie um metodo de acesso que altera o estado do imóvel (por exemplo, de usada para nova com alto
    //acabamento).

    //Crie um metodo compararImoveis, que recebe outro imóvel como parâmetro e retorna o mais caro (com base
    //em calcularValor)

    private String rua;
    private int numeroPorta;
    private String cidade;
    private Tipo tipoImovel;
    private Acabamento tipoAcabamento;
    private double areaTotal;
    private int numeroQuartos;
    private int numeroBanheiros;
    private double areaPiscina;

    public Imovel(String rua, int numeroPorta, String cidade, Tipo tipoImovel, Acabamento tipoAcabamento, double areaTotal, int numeroQuartos, int numeroBanheiros, double areaPiscina) {
        this.rua = rua;
        this.numeroPorta = numeroPorta;
        this.cidade = cidade;
        this.tipoImovel = tipoImovel;
        this.tipoAcabamento = tipoAcabamento;
        this.areaTotal = areaTotal;
        this.numeroQuartos = numeroQuartos;
        this.numeroBanheiros = numeroBanheiros;
        this.areaPiscina = areaPiscina;
    }

    public String getRua() {
        return rua;
    }
    public int getNumeroPorta() {
        return numeroPorta;
    }
    public String getCidade() {
        return cidade;
    }
    public Tipo getTipoImovel() {
        return tipoImovel;
    }
    public Acabamento getTipoAcabamento() {
        return tipoAcabamento;
    }
    public double getAreaTotal() {
        return areaTotal;
    }
    public int getNumeroQuartos() {
        return numeroQuartos;
    }
    public int getNumeroBanheiros() {
        return numeroBanheiros;
    }
    public double getAreaPiscina() {
        return areaPiscina;
    }

    public void exibirDetalhes(){
        System.out.println("Detalhes do imóvel: ");
        System.out.println("Rua " + this.rua + ", nº " + this.numeroPorta + " - " + this.cidade);
        System.out.println("Tipo de imóvel: " + this.tipoImovel);
        System.out.println("Tipo de acabamento: " + this.tipoAcabamento);
        System.out.println("Área total: " + this.areaTotal + "m2 | Área da piscina: " + this.areaPiscina + " m2");
        System.out.println("Número de quartos: " + this.numeroQuartos + " | Número de banheiros: " + this.numeroBanheiros);
    }

    //Crie o metodo calcularValor, que retorna o valor do imóvel com base nas seguintes regras:
    //• Apartamento: cada m² vale 1000€
    //• Casa: cada m² vale 3000€
    //• Mansão: cada m² vale 5000€
    //• Para restauro: preço total tem 50% de desconto
    //• Usada: preço total tem 10% de desconto
    //• Nova: sem desconto
    //• Nova com alto acabamento: valoriza 25%
    //• Cada quarto adiciona 7500€ ao preço
    //• Cada casa de banho adiciona 10500€ ao preço
    //• A piscina custa 1000€/m²

    public void calcularValor(){
        double valor = 0;

        switch (this.tipoImovel){
            case APARTAMENTO:
                valor = areaTotal * 1000;
                break;

            case CASA:
                valor = areaTotal * 3000;
                break;

            case MANSAO:
                valor = areaTotal * 5000;
                break;
        }

        switch (this.tipoAcabamento){
            case PARA_RESTAURO:
                valor = valor / 2;
                break;

            case USADA:
                valor -= (valor * 0.1);
                break;

            case NOVA_COM_ALTO_ACABAMENTO:
                valor += (valor * 0.25);
                break;
        }

        valor += this.numeroQuartos * 7500;

        valor += this.numeroBanheiros * 10500;

        valor -= this.areaPiscina * 1000;

        System.out.println(valor); //Deixar bonitinho, mas tá tudo certo
    }
}
