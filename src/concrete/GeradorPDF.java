package concrete;
import implementation.GeradorArquivo;

public class GeradorPDF implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        System.out.println("[Simulando Exportação PDF...]");
        System.out.println("-------------------------------------");
        System.out.println(conteudo);
        System.out.println("-------------------------------------\n");
    }
}