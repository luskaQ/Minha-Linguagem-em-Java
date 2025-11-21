import java.util.ArrayList;

public class Lexer {
    private String nomeArquivo;
    private String texto;
    private char caractereDaVez;
    private Posicao pos;

    public Lexer(String nomeArquivo, String texto) {
        this.nomeArquivo = nomeArquivo;
        this.texto = texto;
        this.caractereDaVez = '\0';
        this.pos = new Posicao(-1, 0, -1, nomeArquivo, texto);
        this.afrontare();
    }

    public void afrontare(){
        this.pos.avancarPosicao(this.caractereDaVez);
        if(this.pos.getIndice() < texto.length()){
            this.caractereDaVez = texto.charAt(this.pos.getIndice());
        }
        else {
            this.caractereDaVez = '\0';
        }
    }

    public Token intOrFloat() {
        String numStr = "";
        int contadorDePontos = 0;

        while (this.caractereDaVez != '\0' &&
                (this.caractereDaVez == '.' || Character.isDigit(this.caractereDaVez))) {

            if (this.caractereDaVez == '.') {
                if (contadorDePontos == 1) break;
                contadorDePontos++;
            }

            numStr += this.caractereDaVez;
            this.afrontare();
        }

        if (contadorDePontos == 1) {
            return new Token(TipoToken.FLOAT, Double.parseDouble(numStr));
        } else {
            return new Token(TipoToken.INT, Integer.parseInt(numStr));
        }
    }


    public Token varReader()
    {
        String varString = "";
        while(this.caractereDaVez != '\0' && (this.caractereDaVez == '_' ||  Character.isLetterOrDigit(this.caractereDaVez))) {
            varString += this.caractereDaVez;
            this.afrontare();
        }
        return new Token(TipoToken.ID, varString);
    }

    public Pair<ArrayList<Token>, Object> makeToken(){
        ArrayList<Token> tokens = new ArrayList<>();
        while(this.caractereDaVez != '\0'){
            if(this.caractereDaVez == ' ' || this.caractereDaVez == '\n' || this.caractereDaVez == '\r'){
                if(this.caractereDaVez == '\n')
                    tokens.add(new Token(TipoToken.NEWLINE, null));
                this.afrontare();
            }
            else if (Character.isDigit(this.caractereDaVez)) {
                tokens.add(intOrFloat());
            }
            else if (this.caractereDaVez == '+') {
                tokens.add(new Token(TipoToken.SUM, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == '-') {
                tokens.add(new Token(TipoToken.MINUS, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == '/') {
                tokens.add(new Token(TipoToken.DIV, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == '*') {
                tokens.add(new Token(TipoToken.MULT, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == '(') {
                tokens.add(new Token(TipoToken.LPAREN, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == ')') {
                tokens.add(new Token(TipoToken.RPAREN, null));
                this.afrontare();
            }
            else if (this.caractereDaVez == '=') {
                tokens.add(new Token(TipoToken.EQ, null));
                this.afrontare();
            }
            else if (Character.isLetter(this.caractereDaVez) || this.caractereDaVez == '_') {
                tokens.add(varReader());
            }
            else {
                Posicao posAux = this.pos.copiar();
                char charErrado = this.caractereDaVez;
                this.afrontare();
                return new Pair<>(new ArrayList<>(), new CaractereInvalido(posAux, charErrado));
            }
        }

        tokens.add(new Token(TipoToken.EOF, null));
        return new Pair<>(tokens, null);
    }


}
