public class LojaVirtual {

    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("Iniciando processamento de compra de R$" + valor + "...");
        boolean sucesso = metodo.pagar(valor);

        System.out.println("---"); // Separador
        if (sucesso) {
            System.out.println("Resumo: Compra com " + metodo.getNome() + " processada com sucesso!");
        } else {
            System.out.println("Resumo: Falha ao processar a compra com " + metodo.getNome() + ".");
        }
        System.out.println("====================================");
    }
}