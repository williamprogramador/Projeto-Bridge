package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class RelatorioGerencial extends Documento {
    private String indicadores;
    private String analise;

    public RelatorioGerencial(GeradorArquivo gerador, String indicadores, String analise) {
        super(gerador);
        this.indicadores = indicadores;
        this.analise = analise;
    }

    @Override
    public String gerar() {
        String conteudo = "--- RELATÓRIO GERENCIAL ---\n" +
                "Indicadores: " + indicadores + "\n" +
                "Análise de Resultados: " + analise + "\n" +
                "Conclusão: Metas atingidas conforme o esperado.";

        return this.geradorArquivo.escrever(conteudo);
    }
}