package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class NotaFiscal extends Documento {
    private String cliente;
    private String itens;
    private double valorTotal;

    public NotaFiscal(GeradorArquivo gerador, String cliente, String itens, double valorTotal) {
        super(gerador);
        this.cliente = cliente;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    @Override
    public String gerar() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== NOTA FISCAL ELETRÔNICA ===\n");
        sb.append("Cliente: ").append(cliente).append("\n");
        sb.append("Itens:\n").append(itens).append("\n");
        sb.append("Total: R$ ").append(valorTotal).append("\n");
        sb.append("==============================");

        // Retorna o que o gerador (implementação) formatar
        return this.geradorArquivo.escrever(sb.toString());
    }
}