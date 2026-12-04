package Ex01;

public class Main {

    //Na classe Main:
    // a) Crie duas instâncias da classe Pessoa, defina os seus atributos usando o construtor.
    //b) Imprima o seu nome, idade e altura.

    public static void main(String[] args) {

        //Metodo construtor
        Pessoa pessoa1 = new Pessoa("Emily", 33, 1.64);
        Pessoa pessoa2 = new Pessoa("Aliffer", 32, 1.92);

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

        System.out.println("--------------------------------------------");

        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());



    }
}
