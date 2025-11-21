public class Token {
    private TipoToken tipo;
    private Object valor;

    public Token(TipoToken tipo, Object valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    @Override
    public String toString() {
        if(this.valor != null)
        {
            return this.tipo.toString() + ": " + this.valor;
        }
        else
        {
            return this.tipo.toString();
        }
    }

    public TipoToken getTipo() {
        return tipo;
    }

    public void setTipo(TipoToken tipo) {
        this.tipo = tipo;
    }

    public Object getValor() {
        return valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }


}
