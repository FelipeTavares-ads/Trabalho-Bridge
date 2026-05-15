package concrete;
import implementation.GeradorArquivo;

public class GeradorJSON implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("{");
        System.out.println("  \"documento\": \"" + conteudo.replace("\n", " \\n ") + "\"");
        System.out.println("}\n");
    }
}