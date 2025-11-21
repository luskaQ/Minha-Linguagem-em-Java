public class Erro extends RuntimeException {
    private Posicao posicaoErro;
    private String nomeErro;
    private char caracterErro;
    public Erro(Posicao posicaoErro, String nomeErro, char caracterErro) {
        super(nomeErro+": "+caracterErro);
        this.nomeErro = nomeErro;
        this.posicaoErro = posicaoErro;
        this.caracterErro = caracterErro;
    }

    public String printErro() {
        return nomeErro + ": " + caracterErro +
                " Erro -> Linha: " + posicaoErro.getLinha() +
                ", Coluna: " + posicaoErro.getColuna() +
                " Arquivo: " + posicaoErro.getNomeArquivo();
    }
}
