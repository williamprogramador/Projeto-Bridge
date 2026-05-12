package concrete;

import implementation.GeradorArquivo;
import java.io.PrintStream;

public class GeradorJSON implements GeradorArquivo {
    @Override
    public String escrever(String conteudo) {
        String conteudoLimpo = conteudo.replace("\n", "\\n").replace("\"", "\\\"");
        String jsonFinal = "{\n  \"documento\": \"" + conteudoLimpo + "\"\n}";

        try (PrintStream saida = new PrintStream("arquivo.json")) {
            saida.println(jsonFinal);
            System.out.println("Arquivo JSON gerado com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro ao Gerar Arquivo Json " + e);
        }
        return jsonFinal;
    }
}