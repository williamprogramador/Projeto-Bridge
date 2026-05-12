package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class PropostaComercial extends Documento {
    private String clienteInteressado;
    private String servicos;
    private double investimento;

    public PropostaComercial(GeradorArquivo gerador, String cliente, String servicos, double investimento) {
        super(gerador);
        this.clienteInteressado = cliente;
        this.servicos = servicos;
        this.investimento = investimento;
    }

    @Override
    public String gerar() {
        String conteudo = "PROPOSTA COMERCIAL\n" +
                "Para: " + clienteInteressado + "\n" +
                "Descrição dos Serviços: " + servicos + "\n" +
                "Investimento Total: R$ " + investimento + "\n" +
                "Validade da Proposta: 15 dias.";

        return this.geradorArquivo.escrever(conteudo);
    }
}