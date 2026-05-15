import concrete.*;
import abstraction.Documento;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- EXECUTANDO SISTEMA DE DOCUMENTOS (BRIDGE) ---\n");

        Documento relatorio = new RelatorioGerencial(new GeradorPDF(), "KPI de Vendas", "Alta de 15%", "Meta batida");
        relatorio.gerar();

        Documento proposta = new PropostaComercial(new GeradorHTML(), "Desenvolvimento Web", 8500.00);
        proposta.gerar();

        NotaFiscal nf = new NotaFiscal(new GeradorJSON(), "Tavares", "123.456.789-00");
        nf.adicionarItem("Notebook Dell", 4500.00);
        nf.adicionarItem("Mouse Gamer", 150.00);
        nf.gerar();

        Documento contrato = new ContratoSimplificado(new GeradorTXT(), "Empresa X e Tavares", "Cláusula 1: Entrega do software.");
        contrato.gerar();

        Documento relatorioXml = new RelatorioGerencial(new GeradorXML(), "Vendas Internas", "Meta batida", "Sem pendências");
        relatorioXml.gerar();
    }
}