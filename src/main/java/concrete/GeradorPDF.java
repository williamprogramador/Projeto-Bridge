package concrete;

import implementation.GeradorArquivo;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class GeradorPDF implements GeradorArquivo {
    @Override
    public String escrever(String conteudo) {
        String nomeArquivo = "documento_baixado.pdf";
        StringBuilder pdfSimulado = new StringBuilder();
        pdfSimulado.append("%PDF-1.4 (Simulado)\n")
                .append("==========================================\n")
                .append("      ESTE É UM ARQUIVO PDF SIMULADO      \n")
                .append("==========================================\n\n")
                .append(conteudo)
                .append("\n\n==========================================\n")
                .append("%%EOF");

        try (PrintStream out = new PrintStream(nomeArquivo)) {
            out.println(pdfSimulado.toString());
            System.out.println("[SISTEMA]: PDF gerado em: " + nomeArquivo);
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao processar PDF: " + e.getMessage());
        }
        return pdfSimulado.toString();
    }
}