public class ErroExecucao extends Erro {
    public ErroExecucao(Posicao posicaoErro, char caracterErro) {
        super(posicaoErro == null ? new Posicao(0, 0, 0, "Desconhecido", "") : posicaoErro, "Erro de execucao", caracterErro);
    }
}
