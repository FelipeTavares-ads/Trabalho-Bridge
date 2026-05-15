package concrete;

import implementation.GeradorArquivo;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorXML implements GeradorArquivo {
    @Override
    public void escrever(String conteudo) {
        // O "try-with-resources" abre o arquivo e fecha automaticamente
        try (FileWriter writer = new FileWriter("documento_exportado.xml")) {
            writer.write("<xml>\n");
            writer.write("  <conteudo>" + conteudo + "</conteudo>\n");
            writer.write("</xml>");

            System.out.println("✅ Sucesso! Arquivo 'documento_exportado.xml' criado na pasta do projeto.");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}