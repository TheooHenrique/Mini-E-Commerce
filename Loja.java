import java.util.ArrayList;

public class Loja {
    ArrayList<Produto> lista_de_produtos;

    public Loja(){
        this.lista_de_produtos = new ArrayList<>();

        Produto prod = new Produto("biscoito", (float) 2.50, 1);
        this.lista_de_produtos.add(prod);

        prod = new Produto("bolacha", (float) 3.90, 2);
        this.lista_de_produtos.add(prod);

        prod = new Produto("celular", (float) 2500.99, 3);
        this.lista_de_produtos.add(prod);

        prod = new Produto("computador", (float) 5000, 4);
        this.lista_de_produtos.add(prod);

        prod = new Produto("garrafa", (float) 50, 5);
        this.lista_de_produtos.add(prod);
    }

}
