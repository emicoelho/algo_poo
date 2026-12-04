package EX09;

public class Main {

    //a) Instâncie um funcionário, definindo os seus atributos usando o construtor.
    //b) Exiba todos os dados do funcionário.
    //c) Aumente o salário.
    //d) Exiba novamente os dados do funcionário.

    public static void main(String[] args) {

        Funcionario funcionario1 = new Funcionario("Emily", "emi@gmail.com", "IT", 5000.00);

        System.out.println("-------DADOS DO FUNCIONÁRIO---------");
        funcionario1.exibirDetalhes();

        System.out.println("---------AUMENTO DO SALÁRIO-----------");
        System.out.println(funcionario1.aumentarSalario(15));

        System.out.println("-------DADOS ATUALIZADOS DO FUNCIONÁRIO---------");
        funcionario1.exibirDetalhes();
    }
}
