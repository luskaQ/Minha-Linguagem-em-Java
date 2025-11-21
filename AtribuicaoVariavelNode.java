public class AtribuicaoVariavelNode {
    private Token token;
    private Object exprNode;

    public AtribuicaoVariavelNode(Token token, Object exprNode) {
        this.token = token;
        this.exprNode = exprNode;
    }

    public Token getToken() {
        return token;
    }

    public Object getExprNode() {
        return exprNode;
    }
}