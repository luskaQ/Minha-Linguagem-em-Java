public class OpBinario {
    private Object leftNode;
    private Object rightNode;
    private Object opToken;

    public OpBinario(Object leftNode, Object rightNode, Object opToken) {
        this.leftNode = leftNode;
        this.rightNode = rightNode;
        this.opToken = opToken;
    }

    @Override
    public String toString() {
        return leftNode.toString() + " " + opToken.toString() + " " + rightNode.toString();
    }

    public Object getLeftNode() {
        return leftNode;
    }

    public void setLeftNode(Object leftNode) {
        this.leftNode = leftNode;
    }

    public Object getRightNode() {
        return rightNode;
    }

    public void setRightNode(Object rightNode) {
        this.rightNode = rightNode;
    }

    public Token getOpToken() {
        return (Token)opToken;
    }

    public void setOpToken(Token opToken) {
        this.opToken = opToken;
    }
}
