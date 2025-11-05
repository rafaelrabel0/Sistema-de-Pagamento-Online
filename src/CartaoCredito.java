public class CartaoCredito implements MetodoPagamento {
    private String nome = "Cartão de Crédito";
    private double limite = 1000.00;

    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com " + nome + "...");

        if (valor > limite) {
            System.out.println("Falha: Limite (R$" + limite + ") excedido.");
            return false;
        } else {
            this.limite -= valor;
            System.out.println("Sucesso: Pagamento aprovado.");
            System.out.println("Limite restante: R$" + this.limite);
            return true;
        }
    }

    @Override
    public String getNome() {
        return this.nome;
    }
}