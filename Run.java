import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Run {
    public Map<String, Object> nomeVariaveis = new HashMap<String, Object>();

    public Object trawst(Object node)
    {
        if(node instanceof NumberNode)
        {
            return ((NumberNode) node).getToken().getValor();
        }
        if(node instanceof UsoLeituraVariavelNode)
        {
            String nome = ((UsoLeituraVariavelNode) node).getToken().getValor().toString();
            if(!nomeVariaveis.containsKey(nome))
            {
                throw new ErroExecucao(null, 'd' ); // variavel não declarada
            }
            return nomeVariaveis.get(nome);
        }
        if(node instanceof AtribuicaoVariavelNode)
        {
            String nome = ((AtribuicaoVariavelNode) node).getToken().getValor().toString();
            Object valor = trawst(((AtribuicaoVariavelNode) node).getExprNode());
            nomeVariaveis.put(nome, valor);
            return valor;
        }
        if(node instanceof printNode)
        {
            Object valor = trawst(((printNode)node).getExpr());
            System.out.println(valor);
            return valor;
        }
        if(node instanceof OpBinario)
        {
            Object leftObj = trawst(((OpBinario)node).getLeftNode());
            Object rightObj = trawst(((OpBinario)node).getRightNode());
            TipoToken tipo = ((OpBinario)node).getOpToken().getTipo();

            boolean isIntOperation = leftObj instanceof Integer && rightObj instanceof Integer;

            if(tipo == TipoToken.SUM)
            {
                if(isIntOperation)
                    return (Integer)leftObj + (Integer)rightObj;
                else
                    return ((Number)leftObj).doubleValue() + ((Number)rightObj).doubleValue();
            }
            if(tipo == TipoToken.MINUS)
            {
                if(isIntOperation)
                    return (Integer)leftObj - (Integer)rightObj;
                else
                    return ((Number)leftObj).doubleValue() - ((Number)rightObj).doubleValue();
            }
            if(tipo == TipoToken.MULT)
            {
                if(isIntOperation)
                    return (Integer)leftObj * (Integer)rightObj;
                else
                    return ((Number)leftObj).doubleValue() * ((Number)rightObj).doubleValue();
            }
            if(tipo == TipoToken.DIV)
            {
                if(isIntOperation)
                    return (Integer)leftObj / (Integer)rightObj;
                else
                    return ((Number)leftObj).doubleValue() / ((Number)rightObj).doubleValue();
            }
        }
       // System.out.println(node);
        throw new ErroExecucao(null, 'F'); //Falha
    }

    public Object run(String nomeArquivo,  String texto)
    {
        Lexer lexer = new Lexer(nomeArquivo, texto);
        Pair<ArrayList<Token>, Object> par_listaTokens_erro = lexer.makeToken();
        ArrayList<Token> tokens = par_listaTokens_erro.first;
        Object erro = par_listaTokens_erro.second;

        if (erro != null) {
            throw new ErroExecucao(null, 'L'); //l: erro léxico
        }
        Parser parseador = new Parser(tokens);
        Object arvop = parseador.parse();
        if (arvop instanceof ArrayList<?>) {
            Object ultimo = null;
            for (Object instr : (ArrayList<?>) arvop) {
                ultimo = trawst(instr);
            }
            return ultimo;
        }

        return trawst(arvop);
    }


}
