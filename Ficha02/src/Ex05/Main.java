package Ex05;

public class Main {

    //a) Instancie 4 Pessoas, definindo todos os seus atributos.
    //b) Instancie uma Agenda.
    //c) Adicione 2 pessoas à Agenda.
    //d) Liste os contactos
    //e) Adicione mais 2 pessoas à Agenda.
    //f) Lista novamente os contactos.
    //g) Faça uma pesquisa por cidade

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Emily", 33, "Rio Tinto", "emily@gmail", "912 954 102");
        Pessoa pessoa2 = new Pessoa("Aliffer", 32, "Rio Tinto", "aliffer@gmail", "912 123 123");
        Pessoa pessoa3 = new Pessoa("Liam", 5, "Rio Tinto", "liam@gmail", "912 456 456");
        Pessoa pessoa4 = new Pessoa("Silvia", 60, "Criciúma", "silvia@gmail", "9 8812 75 78");

        System.out.println("-------------- Pessoas --------------");
        pessoa1.exibirDetalhes();
        System.out.println();

        pessoa2.exibirDetalhes();
        System.out.println();

        pessoa3.exibirDetalhes();
        System.out.println();

        pessoa4.exibirDetalhes();
        System.out.println();

        Agenda agendaCelular = new Agenda(4); //Tamanho da lista

        System.out.println("-------------- Adicionar Contatos --------------");
        agendaCelular.adicionarPessoa(pessoa1);
        agendaCelular.adicionarPessoa(pessoa2);

        System.out.println();

        System.out.println("-------------- Lista de Contatos --------------");
        agendaCelular.listarContatos();

        System.out.println();

        System.out.println("-------------- Adicionar Contatos --------------");
        agendaCelular.adicionarPessoa(pessoa3);
        agendaCelular.adicionarPessoa(pessoa4);

        System.out.println();

        System.out.println("-------------- Lista de Contatos --------------");
        agendaCelular.listarContatos();

        System.out.println();

        System.out.println("-------------- Pesquisa por cidade --------------");
        agendaCelular.pesquisarContatos("Criciúma");

    }
}
