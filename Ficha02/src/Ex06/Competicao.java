package Ex06;

public class Competicao {

    //Crie uma classe Competicao com os seguintes atributos: nome da competição, país e a lista de Atletas
    //participantes. O construtor recebe o nome, país e número máximo de inscritos e inicializa a lista de contactos
    //(vazia).

    private String nomeCompeticao;
    private String pais;
    private Atleta[] atletas;

    public Competicao(String nomeCompeticao, String pais, int maxInscritos) {
        this.nomeCompeticao = nomeCompeticao;
        this.pais = pais;
        this.atletas = new Atleta[maxInscritos];
    }

    public String getNomeCompeticao() {
        return nomeCompeticao;
    }
    public String getPais() {
        return pais;
    }
    public Atleta[] getAtletas() {
        return atletas;
    }

    //Crie um metodo inscreverAtleta, que recebe um Atleta por parâmetro e adiciona à lista
    public void inscreverAtleta(Atleta novoAtleta){

        for (int i = 0; i < this.atletas.length; i++){

            //Vai verificar se o array está vazio na posição atual, se sim add aquela Pessoa à ele
            if (this.atletas[i] == null){

                this.atletas[i] = novoAtleta;

                System.out.println("Atleta inscrito");
                return; //Finaliza o if, senão vai ficar passando pela mesma Pessoa e add ela a todos os espaços
            }
        }

        System.out.println("Inscrições completas.");
    }

    //Crie um metodo listarParticipantes, que imprime na consola todos os atletas da lista
    public void listarParticipantes(){
        for (int i = 0; i < atletas.length; i++){

            //Verifica se existe alguma informação dentro daquele espaço, senão tiver, não mostra
            if (this.atletas[i] != null){

                this.atletas[i].exibirDetalhes();
            }
        }

        System.out.println();
    }

    //Crie um metodo atletasDaCasa, que imprime na consola todos os atletas cujo país é o mesmo da competição.
    public void atletasDaCasa(){
        for (int i = 0; i < atletas.length; i++){
            if (this.atletas[i] != null && this.atletas[i].getPaisOrigem().equalsIgnoreCase(this.pais)){

                this.atletas[i].exibirDetalhes();
            }
        }

    }
}
