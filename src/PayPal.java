public class PayPal implements MetodoPagamento {
    private String nome = "PayPal";

    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com " + nome + "...");
        // Simulação de etapas do PayPal
        System.out.println("Autenticando usuário no PayPal...");
        System.out.println("Verificando saldo da conta PayPal...");
        System.out.println("Sucesso: Transferência de R$" + valor + " concluída.");
        return true;
    }

    @Override
    public String getNome() {
        return this.nome;
    }
}