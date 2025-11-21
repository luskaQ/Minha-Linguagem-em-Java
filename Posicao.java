public class Posicao {
    private int indice;
    private int linha;
    private int coluna;
    private String nomeArquivo;
    private String texto;
    public Posicao(int indice, int linha, int coluna, String nomeArquivo, String texto) {
        this.indice = indice;
        this.linha = linha;
        this.coluna = coluna;
        this.nomeArquivo =  nomeArquivo;
        this.texto = texto;
    }

    public Posicao avancarPosicao(char caractereDaVez)
    {
        this.indice += 1;
        this.coluna += 1;
        if (caractereDaVez == '\n'){
            this.linha += 1;
            this.coluna = 0;
        }
        return this;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public int getColuna() {
        return coluna;
    }

    public void setColuna(int coluna) {
        this.coluna = coluna;
    }

    public int getLinha() {
        return linha;
    }

    public void setLinha(int linha) {
        this.linha = linha;
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }
    public Posicao copiar() {
        return new Posicao(
                this.indice,
                this.linha,
                this.coluna,
                this.nomeArquivo,
                this.texto
        );
    }
}
