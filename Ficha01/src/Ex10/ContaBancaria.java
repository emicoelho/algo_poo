package Ex10;

public class ContaBancaria {

    //Crie uma classe chamada ContaBancaria que tenha os seguintes atributos: iban, titular e saldo.
    //O construtor deve receber o iban e o titular. O saldo deve ser definido, por predefinição, a 0.
    //Crie o metodo depositar( ) que recebe um valor real por parâmetro e incrementa esse valor ao saldo. Apresente
    //uma mensagem de confirmação, como por exemplo: “1000€ depositados na conta 12345”.
    //Crie o metodo levantar( ) que recebe um valor real por parâmetro e decrementa esse valor ao saldo. Tenha em
    //atenção que, para levantar uma determinada quantia, a conta deve ter saldo suficiente. Caso a conta tenha
    //saldo suficiente, apresenta mensagem de confirmação, como por exemplo: “500€ levantados da conta 12345”.
    //Caso não tenha saldo suficiente, deve apresentar mensagem de erro: “Saldo insuficiente na conta 12345.
    //Levantamento de 4000€ foi recusado”.
    //Crie o metodo transferencia, que recebe a Conta de Destino e o valor a transferir por parâmetro. Tenha em
    //atenção que, para transferir uma determinada quantia, a conta deve ter saldo suficiente. Caso a conta tenha
    //saldo suficiente, apresenta mensagem de confirmação, como por exemplo: “500€ transferidos da conta 12345
    //para a conta 99887”. Caso não tenha saldo suficiente, deve apresentar mensagem de erro: “Saldo insuficiente
    //na conta 12345. Transferência de 4000€ para a conta 99887 foi recusado”. O valor deve ser adicionar e retirado
    //às contas, respetivamente

    private String iban;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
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

    public void exibirDetalhes(){
        System.out.println("Detalhes da Conta: ");
        System.out.println("Titular: " + this.titular);
    }

    public void depositar(double deposito){
        this.saldo += deposito;

        System.out.println(deposito + "€ depositados na conta " + this.iban);
    }

    public void levantar(double saque){
        if (this.saldo >= saque){

            System.out.println(saque + "€ levantados da conta " + this.iban);
            this.saldo -= saque;

        }else {
            System.out.println(saque + " insuficiente na conta " + this.iban + ". Levantamento de " + saque + "€ foi recusado.");

        }
    }

    public void transferencia(ContaBancaria contaDestino, double valorTranferencia){
        if (this.saldo >= valorTranferencia){
            System.out.println(valorTranferencia + "€ transferidos da conta " + this.titular + " para a conta " + contaDestino);
            this.saldo -= valorTranferencia;
        }else {
            System.out.println("Saldo insuficiente na conta " + this.titular + ". Tranferência de " + valorTranferencia + "€ para a conta " + contaDestino +
                               " foi recusado.");
        }
    }

}
