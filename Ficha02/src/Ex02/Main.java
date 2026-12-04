package Ex02;

public class Main {

    // a) Instancie 3 Contas, definindo todos os seus atributos.
    //b) Deposite algum valor nas contas.
    //c) Tente efetuar um empréstimo recusado.
    //d) Tente efetuar um empréstimo válido. (Teste a sua classe para todos os casos cenário)

    public static void main(String[] args) {

        ContaBancariaAtt contaEmi = new ContaBancariaAtt("PT50 123 123","Emily", 1000);
        ContaBancariaAtt contaAli = new ContaBancariaAtt("PT50 456 456", "Aliffer", 1400);
        ContaBancariaAtt contaLiam = new ContaBancariaAtt("PT50 789 789", "Liam", 5000);

        System.out.println("---------------Depósito na conta da Emily----------------");
        contaEmi.depositar(350);

        System.out.println("---------------Depósito na conta do Aliffer----------------");
        contaAli.depositar(120);

        System.out.println("---------------Depósito na conta do Liam----------------");
        contaLiam.depositar(50);

        System.out.println("---------------Pedido de empréstimo da Emily----------------");
        contaEmi.pedirEmprestimo(750);

        //TERMINAR


    }
}
