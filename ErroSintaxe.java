public class ErroSintaxe extends Erro {
    public ErroSintaxe(Posicao posicaoErro, char caracterErro) {
        super(posicaoErro == null ? new Posicao(0, 0, 0, "Desconhecido", "") : posicaoErro, "Erro de sintaxe", caracterErro);
    }
}
