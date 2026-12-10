package Ex05;

public class Agenda {

    //Crie uma classe Agenda com os seguintes atributos: ano de criação e um array de Pessoas chamado
    //listaContactos. O ano de criação deve começar, por defeito, a 2025. O construtor recebe o tamanho da lista de
    //contactos e inicializa a lista de contactos (vazia).

    private int anoCriacao = 2025;
    private Pessoa[] listaContatos;

    public Agenda(int maxInscritos) {
        this.listaContatos = new Pessoa[maxInscritos];
    }

    public int getAnoCriacao() {
        return anoCriacao;
    }
    public Pessoa[] getListaContatos() {
        return listaContatos;
    }

    //Crie um metodo adicionarPessoa, que recebe uma pessoa por parâmetro e adiciona à lista.

    public void adicionarPessoa(Pessoa novoContato){

        for (int i = 0; i < this.listaContatos.length; i++){

            //Vai verificar se o array está vazio na posição atual, se sim add aquela Pessoa à ele
            if (this.listaContatos[i] == null){

                this.listaContatos[i] = novoContato;

                System.out.println("Contato adicionado" );
                return; //Finaliza o if, senão vai ficar passando pela mesma Pessoa e add ela a todos os espaços
            }
        }

        System.out.println("Lista de contatos cheia.");
    }

    //Crie um metodo listarContactos, que imprime na consola todas as pessoas da lista.

    public void listarContatos(){
        for (int i = 0; i < listaContatos.length; i++){

            //Verifica se existe alguma informação dentro daquele espaço, senão tiver, não mostra
            if (this.listaContatos[i] != null){

                this.listaContatos[i].exibirDetalhes();
            }
        }

        System.out.println();
    }

    //Crie um metodo pesquisarContactos, que recebe um parametro String cidadePesquisa, e imprime na consola
    //todas as pessoas da lista que moram naquela cidade.

    public void pesquisarContatos(String cidadePesquisa){

        for (int i = 0; i < listaContatos.length; i++){

            if (this.listaContatos[i] != null && this.listaContatos[i].getCidade().equalsIgnoreCase(cidadePesquisa)){

                this.listaContatos[i].exibirDetalhes();
            }
        }

        }
    }







