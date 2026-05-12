package abstraction;

import implementation.GeradorArquivo;

public abstract class Documento {
    protected GeradorArquivo geradorArquivo;

    public Documento (GeradorArquivo geradorArquivo){
        this.geradorArquivo = geradorArquivo;
    }

    public abstract String gerar();
}
