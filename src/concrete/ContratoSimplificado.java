package concrete;
import abstraction.Documento;
import implementation.GeradorArquivo;

public class ContratoSimplificado extends Documento {
    private String partes;
    private String clausulas;

    public ContratoSimplificado(GeradorArquivo gerador, String partes, String clausulas) {
        super(gerador);
        this.partes = partes;
        this.clausulas = clausulas;
    }

    @Override
    public void gerar() {
        String dados = "CONTRATO SIMPLIFICADO\n" +
                "Partes Envolvidas: " + partes + "\n" +
                "Cláusulas: " + clausulas + "\n" +
                "Assinatura: ___________________________";
        gerador.escrever(dados);
    }
}