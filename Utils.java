
import java.util.ArrayList;

public class Utils {
    float calcularFrete(String cep){
        if ("dimap".equals(cep)){
            return 10000000;
        }
        return 0;
    }

    void imprimirProdutos(ArrayList<Produto> prodlist){
        for (int i = 0; i < prodlist.size() ; ++i){
            System.out.println("Nome: " + prodlist.get(i).nome + "Preço: " + prodlist.get(i).preco);
        }
    }

    Produto getProdutoById(ArrayList<Produto> prodlist, String nomeprod){
        for (int i = 0; i < prodlist.size() ; ++i){
            if (prodlist.get(i).nome.equals(nomeprod)){ return prodlist.get(i);}
        }
        return new Produto( "", 0, -1);
    }
}
