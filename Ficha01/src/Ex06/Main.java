package Ex06;

public class Main {

    //Na classe Main:
    //a) Instância dois Livros, definindo os seus atributos usando o construtor.
    //b) Invoque o metodo de exibirDetalhes para ambos os livros

    public static void main(String[] args) {

        Livro l1 = new Livro("O senhor dos anéis", "Tolkie", "Fantasia", 500, "9789721041028");

        Livro l2 = new Livro("Harry Potter", "JK Rowling", "Fantasia", 350, "9789722300018");

        l1.exibirDetalhes();
        l2.exibirDetalhes();
    }
}
