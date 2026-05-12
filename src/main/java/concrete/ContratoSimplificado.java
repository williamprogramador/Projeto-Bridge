package concrete;

import abstraction.Documento;
import implementation.GeradorArquivo;

public class ContratoSimplificado extends Documento {
    private String contratante;
    private String contratado;
    private String clausulas;

    public ContratoSimplificado(GeradorArquivo gerador, String contratante, String contratado, String clausulas) {
        super(gerador);
        this.contratante = contratante;
        this.contratado = contratado;
        this.clausulas = clausulas;
    }

    @Override
    public String gerar() {
        String conteudo = "CONTRATO DE PRESTAÇÃO DE SERVIÇOS\n" +
                "Partes: " + contratante + " e " + contratado + "\n" +
                "Cláusulas: " + clausulas + "\n" +
                "Assinatura: __________________________";

        return this.geradorArquivo.escrever(conteudo);
    }
}