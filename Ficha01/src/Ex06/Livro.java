package Ex06;

public class Livro {

    //Crie uma classe chamada Livro com o seguintes atributos: título, autor, categoria, número de páginas e ISBN.
    //Crie um metodo chamado exibirDetalhes( ) que imprime na consola todos os atributos do livro.

    private String titulo;
    private String autor;
    private String categoria;
    private int paginas;
    private String isbn;

    public Livro(String titulo, String autor, String categoria, int paginas, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.paginas = paginas;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getCategoria() {
        return categoria;
    }
    public int getPaginas() {
        return paginas;
    }
    public String getIsbn() {
        return isbn;
    }

    public void exibirDetalhes(){
        System.out.println("Detalhes do livro: " + this.titulo + " " + this.autor + " " + this.categoria + " " + this.paginas + " " + this.isbn);
    }

}
