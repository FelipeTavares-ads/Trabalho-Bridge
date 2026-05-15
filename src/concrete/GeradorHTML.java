package concrete;
import implementation.GeradorArquivo;

public class GeradorHTML implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("<html>");
        System.out.println("<body>");
        System.out.println("  <pre>" + conteudo + "</pre>");
        System.out.println("</body>");
        System.out.println("</html>\n");
    }
}