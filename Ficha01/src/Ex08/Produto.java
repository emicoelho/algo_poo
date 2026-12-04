package Ex08;

public class Produto {

    //Crie uma classe chamada Produto com os seguinte atributos: nome, preço e quantidade em stock.
    //O construtor deve receber o nome e o preço. A quantidade em stock deve começar, por predefinição, a 0.
    //Crie métodos de acesso get para todos os atributos. Crie metodo de acesso set para o preço.
    //Crie um metodo para adquirirStock, que recebe um inteiro como parâmetro e incrementa ao stock existente,
    //deve apresentar mensagem de confirmação.
    //Crie um metodo para venderProduto, que recebe um inteiro como parâmetro que é a quantidade a ser vendida,
    //analise se temos stock suficiente para satisfazer o pedido. Se tivermos stock, efetuamos a venda, apresentamos
    //uma mensagem de sucesso incluindo o total da compra, e decrementamos ao stock. Se não tivermos stock,
    //apresentamos mensagem de indisponibilidade de stock, e não alteramos o stock, uma vez que a venda não é
    //efetuada.

    private String nome;
    private double preco;
    private int quantidade = 0;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidade() {
        return quantidade;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void exibirDetalhes(){
        System.out.println("Detalhes do produto: ");
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: " + this.preco);
        System.out.println("Quantidade: " + this.quantidade);
    }

    public int adquirirStock(int add){ //Arrumar porque é void, pra não retornar e só mostrar depois a aquisição no main
        this.quantidade += add;
        System.out.println("Aquisição de stock: " + add);

        return this.quantidade;
    }

    public int venderProduto(int quantidade){ //Mesma coisa do adquirir
        if (this.quantidade >= quantidade){
             double venda = quantidade * this.preco;

            System.out.println("Venda efetuada com sucesso. Total: " + venda);

            this.quantidade -= quantidade;
        }else {
            System.out.println("Quantidade de produto indisponível!");
        }
        return quantidade;
    }

}
