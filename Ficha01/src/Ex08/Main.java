package Ex08;

public class Main {

    //No Main:
    //a) Instancie três produtos, definindo os seus atributos usando o construtor.
    //b) Adquira stock para cada um deles.
    //c) Tente fazer uma compra válida.
    //d) Tente fazer uma compra inválida.
    //e) Troque o preço de um produto.
    //f) Tente fazer uma compra válida.
    //g) Imprima o stock dos três produtos (verifique se estão como esperado)

    public static void main(String[] args) {

        Produto produto1 = new Produto("Caneta", 1.50, 200);
        Produto produto2 = new Produto("Borracha", 1.10, 150);
        Produto produto3 = new Produto("Lápis", 0.65, 301);

        produto1.exibirDetalhes();

        System.out.println("------COMPRA DE PRODUTOS--------");
        System.out.println("Stock atualizado: " + produto1.adquirirStock(20));

        System.out.println("------VENDA DE PRODUTOS--------");
        System.out.println(produto1.venderProduto(30));
        System.out.println(produto1.venderProduto(201)); //Venda inválida



        produto2.exibirDetalhes(); //Ver como faço pra imprimir os detalhes de produtos que não sejam o primeiro

        System.out.println("------COMPRA DE PRODUTOS--------");
        System.out.println("Stock atualizado: " + produto2.adquirirStock(52));

        System.out.println("------VENDA DE PRODUTOS--------");
        System.out.println(produto2.venderProduto(30));
        System.out.println(produto2.venderProduto(500)); //Venda inválida

        System.out.println("------ATUALIAZACÃO DE VALOR DE PRODUTOS---------");
        produto1.setPreco(1.36);
        System.out.println("Novo valor: " + produto1.getPreco());



        produto3.exibirDetalhes();

        System.out.println("------COMPRA DE PRODUTOS--------");
        System.out.println("Stock atualizado: " + produto3.adquirirStock(20));

        System.out.println("------VENDA DE PRODUTOS--------");
        System.out.println(produto3.venderProduto(30));
        System.out.println(produto3.venderProduto(333)); //Venda inválida
    }
}
