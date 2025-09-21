import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Utils util = new Utils();
        Loja lj = new Loja();

        System.out.println("Olá usuário! Digite seu nome (obrigatório) --> ");
        Scanner scanner = new Scanner(System.in);
        String nome = scanner.nextLine();

        System.out.println("Digite seu cep (Opcional) --> ");
        String cep = scanner.nextLine();


        Usuario user;
        if (cep.isEmpty()){
             user = new Usuario(nome);
        }
        else {
            user = new Usuario(nome, cep);
        }



        while(true){

            System.out.println("O que deseja fazer agora?");
            System.out.println("1 para adicionar item ao carrinho");
            System.out.println("2 para remover item do carrinho");
            System.out.println("3 para comprar os itens do carrinho");

            String opt = scanner.nextLine();
            if ("1".equals(opt)){
                System.out.println("Aqui está a lista de produtos: ");
                util.imprimirProdutos(lj.lista_de_produtos);

                System.out.println("Digite o nome do produto que quer adicionar ao carrinho: ");
                String addcar = scanner.nextLine();
                user.adicionarNoCarrinho(util.getProdutoById(lj.lista_de_produtos, addcar));
                System.out.println("Seu carrinho: ");
                util.imprimirProdutos(user.carrinho); //TEM QUE VIRAR GET
            }
            else if ("2".equals(opt)){
                System.out.println("Aqui está o seu carrinho: ");
                util.imprimirProdutos(user.carrinho);

                System.out.println("Digite o nome do produto que quer retirar do carrinho: ");
                String rmvcar = scanner.nextLine();
                user.removerDoCarrinho(util.getProdutoById(user.carrinho, rmvcar));
                System.out.println("Seu carrinho: ");
                util.imprimirProdutos(user.carrinho); //TEM QUE VIRAR GET

            }
            else if("3".equals(opt)){
                user.pagar();
            }
        }
    }
}