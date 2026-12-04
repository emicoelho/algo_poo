package Ex07;

public class Main {

    //No Main:
    //a) Instância dois Alunos, definindo os seus atributos usando o construtor, um deles com média de 15
    //e outro com média de 7.5.
    //b) Invoque o metodo situacaoAprovacao( ) de forma a imprimir se um aluno está ou não aprovado

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("José", 25, "jose@gmail.com", "Arquitetura", 15);
        Aluno aluno2 = new Aluno("Manuela", 21, "manuela@gmail.com", "Medicina", 7.5);

        aluno1.exibirDetalhes();

        aluno1.felizAniversario();
        System.out.println("Aprovado? " + aluno1.situacaoAprovado());

        aluno1.exibirDetalhes();
        System.out.println("Aprovado? " + aluno1.situacaoAprovado());

        System.out.println("-----------ALUNO 2------------------");

        aluno2.exibirDetalhes();

        aluno2.felizAniversario();
        System.out.println("Aprovado? " + aluno2.situacaoAprovado());

        aluno2.exibirDetalhes();
        System.out.println("Aprovado? " + aluno2.situacaoAprovado());
    }
}
