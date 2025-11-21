public class CaractereInvalido extends Erro {
    public CaractereInvalido(Posicao posicaoErro, char caracterErro) {
        super(posicaoErro, "Erro de caractere invalido", caracterErro);
    }
}
