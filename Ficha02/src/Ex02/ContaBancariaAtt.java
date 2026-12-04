package Ex02;

public class ContaBancariaAtt {

    //Atualize a classe ContaBancaria e acrescente os seguintes atributos: ano de abertura, margem de emprestimo e
    //valor em divida. O ano de abertura deve ser definido, por predefinição, a 2025. A margem de emprestimo deve
    //ser definida, por predefinição, a 0.5 (que representa 50%). O valor em dívida deve ser definido, por predefinição
    //a 0. Sendo assim, o construtor não muda a nível de parâmetros.

    private String iban;
    private String titular;
    private double saldo = 0;
    private int anoAbertura = 2025;
    private double margemEmprestimo = 0.5;
    private double valorDivida = 0;

    public ContaBancariaAtt(String iban, String titular, double saldo) {
        this.iban = iban;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getIban() {
        return iban;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
    public int getAnoAbertura() {
        return anoAbertura;
    }
    public double getMargemEmprestimo() {
        return margemEmprestimo;
    }
    public double getValorDivida() {
        return valorDivida;
    }

    public void exibirDetalhes(){
        System.out.println("Detalhes da Conta: ");
        System.out.println("Titular: " + this.titular);
    }

    public void depositar(double deposito){
        this.saldo += deposito;

        System.out.println(deposito + "€ depositados na conta " + this.titular);
        System.out.println("Novo valor de saldo: " + this.saldo);
    }

    public void levantar(double saque){
        if (this.saldo >= saque){

            System.out.println(saque + "€ levantados da conta " + this.iban);
            this.saldo -= saque;

        }else {
            System.out.println(saque + " insuficiente na conta " + this.iban + ". Levantamento de " + saque + "€ foi recusado.");

        }
    }

    public void transferencia(ContaBancariaAtt contaDestino, double valorTranferencia){
        if (this.saldo >= valorTranferencia){
            System.out.println(valorTranferencia + "€ transferidos da conta " + this.titular + " para a conta " + contaDestino);
            this.saldo -= valorTranferencia;
        }else {
            System.out.println("Saldo insuficiente na conta " + this.titular + ". Tranferência de " + valorTranferencia + "€ para a conta " + contaDestino +
                    " foi recusado.");
        }
    }


    //Crie o metodo pedirEmprestimo, deve receber como parâmetro, o valor a pedir (em €). Seguidamente, avalia se
    //a conta pode pedir um emprestimo com esse valor. Para tal, teremos de multiplicar o saldo pela margem de
    //emprestimo para perceber o limite de valor a emprestar. A seguir, sabemos que este banco não faz multiplo
    //emprestimo, ou seja, se a Conta tiver um valor em divida, o novo pedido é automáticamente desconsiderado.
    //Caso o emprestimo seja concedido, aumento o valor pedido ao saldo da conta e aumenta o valor pedido ao
    //valor em dívida, apresentando no fim uma mensagem de confirmação. Caso não seja concedido, apresenta uma
    //mensagem de erro com a razão de recusa (valor muito alto ou divida ativa).


    public void pedirEmprestimo(double valorPedido){
        double margem = this.saldo * this.margemEmprestimo;
        System.out.println("Margem: " + margem);

        if (valorDivida > 0){
            System.out.println("ERRO: Dívida ativa.");
        } else if (valorPedido > margem) {
            System.out.println("ERRO: Valor muito alto.");
        }else {
            this.saldo += valorPedido;
            this.valorDivida += valorPedido;

            System.out.println("Novo saldo: " + this.saldo);
            System.out.println("Novo valor da dívida: " + this.valorDivida);
        }

    }


}


