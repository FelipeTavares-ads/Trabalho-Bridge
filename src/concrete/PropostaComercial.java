package concrete;
import abstraction.Documento;
import implementation.GeradorArquivo;

public class PropostaComercial extends Documento {
    private String servico;
    private double valor;

    public PropostaComercial(GeradorArquivo gerador, String servico, double valor) {
        super(gerador);
        this.servico = servico;
        this.valor = valor;
    }

    @Override
    public void gerar() {
        String dados = "PROPOSTA COMERCIAL\n" +
                "Serviço/Produto: " + servico + "\n" +
                "Valor: R$ " + valor;
        gerador.escrever(dados);
    }
}