package Ex03;

public class Main {

    //a) Instancie um Animal, definindo todos os seus atributos.
    //b) O animal faz barulho.
    //c) Tente alimentar o animal com algo que ele não gosta (verifique se o peso se mantém igual).
    //d) Alimento o animal com algo que ele gosta.

    public static void main(String[] args) {

        Animal caramelo = new Animal("Caramelo", "Cão", "Brasil", 20.0, new String[]{"Racão", "Bife", "Frango"}, ReinoAnimal.MAMIFERO);
        caramelo.exibirDetalhes();

        Animal orelhudo = new Animal("Orelhudo", "Elefante", "Congo", 680.0, new String[]{"Folhas", "Fruta"}, ReinoAnimal.MAMIFERO);
        orelhudo.exibirDetalhes();

        System.out.println("-------------------------------------------------------------------");

        caramelo.comer("Frango", 500);
        orelhudo.comer("Chocolate", 1000);

        caramelo.exibirDetalhes();
        orelhudo.exibirDetalhes();
    }
}
