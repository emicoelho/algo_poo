package Ex03;

public class Animal {

    //Crie uma classe Animal com os seguintes atributos: nome, espécie, país de origem, peso (em Kg), alimentação
    //(array de Strings) e classe do reino animal (MAMÍFERO, ANFÍBIO, AVE, PEIXE, RÉPTIL). O construtor recebe todos
    //os atributos nos parâmetros.
    //Crie o metodo fazerBarulho que, de acordo com o reino animal, faz um barulho diferente:
    //• MAMÍFERO: Tinoninoni
    //• ANFÍBIO: Brrrrrr
    //• AVE: Kwak Kwak
    //• PEIXE: Blub Blub Splash
    //• RÉPTIL: Psssssss
    //Crie o metodo comer que recebe uma String por parâmetro que representa o alimento, e um double que é o
    //peso do alimento em gramas. Se o alimento constar no array de alimentos do Animal (porque ele come esse
    //alimento), então o animal come, aumenta o seu peso, e apresenta uma mensagem de confirmação “O {espécie}
    //{nome} comeu {alimento}”. Para além disso, como o animal está contente, faz barulho por ter comido.
    //Caso o alimento não conste no array de alimentação, então o animal recusa a comida, o peso não muda e
    //apresenta uma mensagem de erro “O {espécie} {nome} não comeu {alimento}”. Como está triste, não faz
    //barulho


    private String nome;
    private String especie;
    private String paisOrigem;
    private Double pesoKg;
    private String[] alimentacao;
    private ReinoAnimal reino;

    public Animal(String nome, String especie, String paisOrigem, Double pesoKg, String[] alimentacao, ReinoAnimal reino) {
        this.nome = nome;
        this.especie = especie;
        this.paisOrigem = paisOrigem;
        this.pesoKg = pesoKg;
        this.alimentacao = alimentacao;
        this.reino = reino;
    }

    public String getNome() {
        return nome;
    }
    public String getEspecie() {
        return especie;
    }
    public String getPaisOrigem() {
        return paisOrigem;
    }
    public Double getPesoKg() {
        return pesoKg;
    }
    public String[] getAlimentacao() {
        return alimentacao;
    }
    public ReinoAnimal getReino() {
        return reino;
    }

    public void fazerBarulho(){
        switch (this.reino){
            case MAMIFERO:
                System.out.println("Tinoninoni");
                break;

            case REPTIL:
                System.out.println("Brrrrrr");
                break;

            case AVE:
                System.out.println("Kwak Kwak");
                break;

            case PEIXE:
                System.out.println("Blub Blub Splash");
                break;

            case ANFIBIO:
                System.out.println("Psssssss");
                break;

            default:
                System.out.println("Animal não encontrado. ");
                break;
        }
    }

    public void comer(String alimento, double pesoGr){

        boolean gostaComida = false;

        for (int i = 0; i < this.alimentacao.length; i++){
            if (this.alimentacao[i].equalsIgnoreCase(alimento)){
                gostaComida = true;
            }
        }

        if (gostaComida){
            System.out.println(this.nome + " comeu " + alimento);
            this.pesoKg += pesoGr / 1000;
            fazerBarulho();
        }else {
            System.out.println(this.nome + " não comeu " + alimento + " porque não gostou!");
        }
    }

    public void exibirDetalhes(){
        System.out.println(this.nome + " | " + this.especie + " | " + this.paisOrigem + " | " + this.reino + " | " + this.pesoKg + "kg.");
        System.out.println("Comida favorita: ");

        for (int i = 0; i < this.alimentacao.length; i++){
            System.out.println(this.alimentacao[i] + " ");
        }

        System.out.println();
    }
}
