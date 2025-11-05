public class Boleto implements MetodoPagamento {
    private String nome = "Boleto";

    @Override
    public boolean pagar(double valor) {
        System.out.println("Processando pagamento de R$" + valor + " com " + nome + "...");

        // Gera um código de barras simulado
        String codigoBarras = "84670000001 7 43590021033 1 80120130287 3";

        System.out.println("Boleto gerado com sucesso.");
        System.out.println("Código: " + codigoBarras);
        System.out.println("Valor: R$" + valor);
        System.out.println("Status: Pagamento pendente. Aguardando compensação.");
        return true;
    }

    @Override
    public String getNome() {
        return this.nome;
    }
}