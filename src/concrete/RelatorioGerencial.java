package concrete;
import abstraction.Documento;
import implementation.GeradorArquivo;

public class RelatorioGerencial extends Documento {
    private String indicadores;
    private String resultados;
    private String observacoes;

    public RelatorioGerencial(GeradorArquivo gerador, String indicadores, String resultados, String observacoes) {
        super(gerador);
        this.indicadores = indicadores;
        this.resultados = resultados;
        this.observacoes = observacoes;
    }

    @Override
    public void gerar() {
        String dados = "RELATÓRIO GERENCIAL\n" +
                "Indicadores: " + indicadores + "\n" +
                "Resultados: " + resultados + "\n" +
                "Observações: " + observacoes;
        gerador.escrever(dados);
    }
}