package Ex01;

public class Pessoa {


    // Escreva um programa onde cria uma classe Pessoa com atributos de nome, idade e altura.
    //Defina os métodos de acesso (getters) para todos os atributos.

        private String nome;
        private int idade;
        private double altura;

        //Método construtor
        public Pessoa(String nome, int idade, double altura){
            this.nome = nome;
            this.idade = idade;
            this.altura = altura;
        }

        public String getNome(){
            return nome;
        }

        public int getIdade(){
            return idade;
        }

        public double getAltura(){
            return altura;
        }
    }

