package concrete;

import implementation.GeradorArquivo;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class GeradorTXT implements GeradorArquivo {
    @Override
    public String escrever(String conteudo) {
        try (PrintStream saida = new PrintStream("arquivo.txt")) {
            saida.println(conteudo);
            System.out.println("Arquivo de Texto Gerado com Sucesso!");
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao gerar o arquivo: " + e.getMessage());
        }
        return conteudo;
    }
}