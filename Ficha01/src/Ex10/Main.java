package Ex10;

public class Main {

    //a) Instancie três contas, definindo os seus atributos usando o construtor.
    //b) Deposite alguns valores nas contas.
    //c) Tente efetuar um levantamento válido.
    //d) Tente efetuar um levantamento inválido.
    //e) Tente efetuar uma transferência inválida.
    //f) Tente efetuar uma transferência válida.
    //g) A cada operação efetuada pode ir exibindo os detalhes das três contas para acompanhar as
    //evoluções dos saldos.

    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("P50 123 456", "João");
        ContaBancaria conta2 = new ContaBancaria("P50 789 101 112", "Maria");

        System.out.println("----------Conta Bancária------------");
        conta1.exibirDetalhes();

        System.out.println("----------Depósito------------");


        System.out.println("----------Levantar------------");


        //Levantamento sem saldo suficiente


        System.out.println("----------Tranferência------------");
        conta1.transferencia(conta2, 20);

        //Transferência sem saldo suficiente
        conta1.transferencia(conta2, 500);



    }
}
