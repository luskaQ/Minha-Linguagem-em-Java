import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Shell {

    public static void executarArquivo(String caminhoArquivo) {
        if (!caminhoArquivo.endsWith(".kas")) {
            System.out.println("A extensão deve ser .kas");
            return;
        }

        String texto;

        try {
            texto = new String(Files.readAllBytes(Paths.get(caminhoArquivo)));
        } catch (IOException e) {
            System.out.println("Arquivo não encontrado");
            return;
        }

        Run runObj = new Run();

        try {
            Object resultado = runObj.run(caminhoArquivo, texto);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            return;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Para rodar:");
            System.out.println("java Shell <arquivo.kas>");
            return;
        }

        executarArquivo(args[0]);
    }
}
