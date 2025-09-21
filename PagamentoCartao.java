public class PagamentoCartao extends Pagamento {
    @Override
    float Processar(){ //Override
        System.out.println("(LÓGICA DO PAGAMENTO CARTÃO)");
        return 0;
    }

    public PagamentoCartao(float valor) {
        this.preco = valor;
    }
    
}