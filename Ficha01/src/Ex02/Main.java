package Ex02;

public class Main {

    //Na classe Main:
    //a) Crie uma instância da classe Edifício, definindo os seus atributos usando o construtor.
    //b) Imprima na consola as específicações do edifício.
    //c) Troque a cor do edifício (usando o set apropriado).
    //d) Imprima na consola as específicações do edifício.
    //e) Tente trocar outro atributo (como por exemplo: rua ou cidade). Irá perceber que não é permitido,
    //pois na altura da criação da classe, ao não definirmos um metodo de acesso set para esses
    //atributos, bloqueamos a sua alteração.
    public static void main(String[] args) {

        // Instância
        Edificio edificio = new Edificio("Pávia", "Rua do Rio Maina", "Criciúma", "Azul", 10, true);

        //Imprimir as especificações
        System.out.println(edificio.getNome());
        System.out.println(edificio.getRua());
        System.out.println(edificio.getCidade());
        System.out.println(edificio.getCorFachada());
        System.out.println(edificio.getAndares());
        System.out.println(edificio.isGaragem());

        //Trocar a cor da fachada
        edificio.setCorFachada("Laranja");

        //Imprimir as específicações com a nova cor da fachada
        System.out.println(edificio.getNome());
        System.out.println(edificio.getRua());
        System.out.println(edificio.getCidade());
        System.out.println(edificio.getCorFachada());
        System.out.println(edificio.getAndares());
        System.out.println(edificio.isGaragem());

        //Não dá pra trocar um atributo que não foi definido com setter
    }

}
