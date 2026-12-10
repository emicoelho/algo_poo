package Ex05;

public class Pessoa {

    //Crie uma classe Pessoa com os seguintes atributos: nome, idade, cidade, email, telemóvel.
    //Crie um metodo exibirDetalhes, que mostra na consola os detalhes da Pessoa.

    private String nome;
    private int idade;
    private String cidade;
    private String email;
    private String telefone;

    public Pessoa(String nome, int idade, String cidade, String email, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }
    public int getIdade() {
        return idade;
    }
    public String getCidade() {
        return cidade;
    }
    public String getEmail() {
        return email;
    }
    public String getTelefone() {
        return telefone;
    }

    public void exibirDetalhes(){
        System.out.println("Dados da pessoa: ");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Cidade: " + this.cidade);
        System.out.println("Email: " + this.email);
        System.out.println("Telefone: " + this.telefone);
    }



}
