package concrete;

import implementation.GeradorArquivo;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class GeradorHTML implements GeradorArquivo {
    @Override
    public String escrever(String conteudo) {
        StringBuilder html = new StringBuilder();
        html.append("<html>\n");
        html.append("<body style='font-family: sans-serif;'>\n");
        html.append("  <h1>Documento Exportado</h1>\n");
        html.append("  <pre style='background: #f4f4f4; padding: 15px; border: 1px solid #ccc;'>\n");
        html.append(conteudo).append("\n");
        html.append("  </pre>\n");
        html.append("</body>\n");
        html.append("</html>");

        try (PrintStream saida = new PrintStream("arquivo.html")) {
            saida.println(html.toString());
            System.out.println("Arquivo HTML gerado na raiz!");
        } catch (FileNotFoundException e) {
            System.err.println("Erro: " + e.getMessage());
        }

        return html.toString();
    }
}