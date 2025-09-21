public class PagamentoPix extends Pagamento{
    @Override
    float Processar(){ //Override
        System.out.println("(LÓGICA DO PAGAMENTO PIX)");
        return 0;
    }

    public PagamentoPix(float valor) {
        this.preco = valor;
    }
}
