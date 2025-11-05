public class SistemaPagamentoTeste {

    public static void main(String[] args) {

        System.out.println("========= TESTE DO SISTEMA DE PAGAMENTO =========");
        LojaVirtual minhaLoja = new LojaVirtual();
        MetodoPagamento metodoCartao = new CartaoCredito();
        MetodoPagamento metodoPayPal = new PayPal();
        MetodoPagamento metodoBoleto = new Boleto();
        minhaLoja.processarCompra(150.75, metodoPayPal);
        minhaLoja.processarCompra(320.00, metodoBoleto);
        minhaLoja.processarCompra(450.00, metodoCartao);
        minhaLoja.processarCompra(700.00, metodoCartao);
    }
}