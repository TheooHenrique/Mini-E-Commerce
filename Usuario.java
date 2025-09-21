import java.util.ArrayList;
import java.util.Scanner;

public class Usuario {
    String nome;
    String cep;
    ArrayList<Produto> carrinho;
    float preco_carrinho = 0;
    Utils util;

    void adicionarNoCarrinho(Produto prod){
        this.carrinho.add(prod);
        preco_carrinho += prod.preco;
    }
    void removerDoCarrinho(Produto prod){
        this.carrinho.remove(prod);
        preco_carrinho -= prod.preco;
    }

    void pagar(){
        float preco_entrega = util.calcularFrete(cep);
        Pagamento pagamento;
        System.out.println("Qual seu método de pagamento? C para cartão e P para pix");
        Scanner input = new Scanner(System.in);

        if ("P".equals(input.nextLine())){
            pagamento = new PagamentoPix(preco_entrega + preco_carrinho); 
            pagamento.Processar();
        }
        else if ("C".equals(input.nextLine())){
            pagamento = new PagamentoCartao(preco_entrega + preco_carrinho);
            pagamento.Processar();
        }
    }

    void comprarCarrinho(String cep){
        this.pagar();
        this.carrinho.remove(util.getProdutoById(carrinho, nome))  //COntinuar daqui
    }

    //Overload
    public Usuario(){

    }
    public Usuario(String nome, String cep) {
        this.nome = nome;
        this.cep = cep;
        ArrayList<Produto> carrinho = new ArrayList<Produto>();
    }
    public Usuario(String nome){
        this.nome = nome;
        this.cep = "dimap";
        ArrayList<Produto> carrinho = new ArrayList<Produto>();
    }
}
