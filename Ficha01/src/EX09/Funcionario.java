package EX09;

public class Funcionario {

    //Crie uma classe chamada Funcionário com os seguintes atributos: nome, email, departamento e salário.
    //O construtor deve receber todos os atributos. Crie métodos de acesso get para todos os atributos. Crie metodo
    //de acesso set para o departamento.
    //Crie o metodo aumentarSalario que recebe um valor real por parâmetro que representa a percentagem do
    //aumento a ser aplicado (por exemplo: recebe 15, representa um aumento de 15%).

    private String nome;
    private String email;
    private String departamento;
    private Double salario;

    public Funcionario(String nome, String email, String departamento, Double salario) {
        this.nome = nome;
        this.email = email;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }
    public String getEmail() {
        return email;
    }
    public String getDepartamento() {
        return departamento;
    }
    public Double getSalario() {
        return salario;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void exibirDetalhes(){
        System.out.println("Detalhes do funcionário: ");
        System.out.println("Nome: " + this.nome);
        System.out.println("Email: " + this.email);
        System.out.println("Departamento: " + this.departamento);
        System.out.println("Salário: " + this.salario);
    }

    public double aumentarSalario(double percentagemAumento){
        System.out.println("Percentagem de aumento: " + percentagemAumento + "%");

        this.salario = (this.salario * percentagemAumento)/100 + this.salario;
        return this.salario;
    }


}
