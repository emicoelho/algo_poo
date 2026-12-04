package Ex07;

public class Aluno {

    //Crie uma classe chamada Aluno com os seguintes atributos: nome, idade, email, curso e média.
    //O construtor deve receber os cinco atributos. Crie métodos de acesso get para todos os atributos. Crie métodos
    //de acesso set para o curso e para a média. Crie um metodo felizAniversario( ) que aumenta 1 à idade do Aluno.
    //Crie um metodo boolean situacaoAprovacao( ) que com base na média retorna true se o aluno tiver aprovação
    //ou false se o aluno estiver reprovado (se a média for maior que 9.5, considera-se aprovado)

        private String nome;
        private int idade;
        private String email;
        private String curso;
        private double media;

        public Aluno(String nome, int idade, String email, String curso, double media) {
            this.nome = nome;
            this.idade = idade;
            this.email = email;
            this.curso = curso;
            this.media = media;
        }

        public String getNome() {
            return nome;
        }
        public int getIdade() {
            return idade;
        }
        public String getEmail() {
            return email;
        }
        public String getCurso() {
            return curso;
        }
        public double getMedia() {
            return media;
        }

        public void setCurso(String curso) {
            this.curso = curso;
        }
        public void setMedia(double media) {
            this.media = media;
        }


        public int felizAniversario(){
            return this.idade ++;
        }

        public boolean situacaoAprovado(){
            if (this.media >= 9.5){
                return true;
            }else {
                return false;
            }
        }

    public void exibirDetalhes(){
        System.out.println("Detalhes do aluno: " + this.nome + " " + this.idade + " " + this.email + " " + this.curso + " " + this.media);
    }
}
