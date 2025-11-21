import java.util.ArrayList;
import java.util.Objects;

public class Parser {
    private ArrayList<Token> tokens;
    private int tokenIndex;
    private Token tokenDaVez;

    public Parser(ArrayList<Token> tokens) {
        this.tokens = tokens;
        this.tokenIndex = -1;
        this.advance();
    }

    // avança e atualiza tokenDaVez
    public Token advance() {
        this.tokenIndex++;
        if (this.tokenIndex < this.tokens.size()) {
            this.tokenDaVez = this.tokens.get(this.tokenIndex);
        } else {
            this.tokenDaVez = new Token(TipoToken.EOF, null);
        }
        return this.tokenDaVez;
    }

    public void ecnavda() {
        this.tokenIndex--;
        if (this.tokenIndex >= 0 && this.tokenIndex < this.tokens.size())
            this.tokenDaVez = this.tokens.get(this.tokenIndex);
        else
            this.tokenDaVez = new Token(TipoToken.EOF, null);
    }

    public Token peek(int n) {
        int idx = this.tokenIndex + n;
        if (idx >= 0 && idx < this.tokens.size()) {
            return this.tokens.get(idx);
        }
        return new Token(TipoToken.EOF, null);
    }

    public Token current() {
        return this.tokenDaVez;
    }

    public Object factor() {
        Token tok = this.tokenDaVez;

        if (tok.getTipo() == TipoToken.INT || tok.getTipo() == TipoToken.FLOAT) {
            NumberNode node = new NumberNode(tok);
            this.advance();
            return node;
        }
        if (tok.getTipo() == TipoToken.ID) {
            // uso de variável
            UsoLeituraVariavelNode node = new UsoLeituraVariavelNode(tok);
            this.advance();
            return node;
        }
        if (tok.getTipo() == TipoToken.LPAREN) {
            this.advance();
            Object exprNode = this.expr();
            if (this.tokenDaVez.getTipo() == TipoToken.RPAREN) {
                this.advance();
                return exprNode;
            }
            throw new ErroSintaxe(null, ')'); // faltou )
        }
        throw new ErroSintaxe(null, 'w'); // esperando var, num ou '('
    }

    public Object term() {
        Object left = this.factor();
        while (this.tokenDaVez.getTipo() == TipoToken.MULT || this.tokenDaVez.getTipo() == TipoToken.DIV) {
            Token operador = this.tokenDaVez;
            this.advance();
            Object right = this.factor();
            left = new OpBinario(left, right, operador);
        }
        return left;
    }

    public Object expr() {
        Object left = this.term();
        while (this.tokenDaVez.getTipo() == TipoToken.SUM || this.tokenDaVez.getTipo() == TipoToken.MINUS) {
            Token operador = this.tokenDaVez;
            this.advance();
            Object right = this.term();
            left = new OpBinario(left, right, operador);
        }
        return left;
    }

    public Object capitalismo() {
        Token tok = this.tokenDaVez;

        if (tok.getTipo() == TipoToken.NEWLINE) {
            this.advance();
            return null;
        }

        if (tok.getTipo() == TipoToken.ID && tok.getValor() != null
                && tok.getValor().toString().equalsIgnoreCase("PRINT")) {
            this.advance();
            Object exprNode = this.expr();
            return new printNode(exprNode);
        }

        if (tok.getTipo() == TipoToken.ID && peek(1).getTipo() == TipoToken.EQ) {
            Token varTok = tok;
            this.advance();
            this.advance();
            Object exprNode = this.expr();
            return new AtribuicaoVariavelNode(varTok, exprNode);
        }

        return this.expr();
    }

    public ArrayList<Object> parse() {
        ArrayList<Object> instrucoes = new ArrayList<>();

        while (this.tokenDaVez.getTipo() == TipoToken.NEWLINE) {
            this.advance();
        }
        while (this.tokenDaVez.getTipo() != TipoToken.EOF) {
            Object instr = this.capitalismo();
            if (instr != null) {
                instrucoes.add(instr);
            }

            while (this.tokenDaVez.getTipo() == TipoToken.NEWLINE) {
                this.advance();
            }
        }

        return instrucoes;
    }
}
