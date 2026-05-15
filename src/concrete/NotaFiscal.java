package concrete;
import abstraction.Documento;
import implementation.GeradorArquivo;
import java.util.ArrayList;
import java.util.List;

public class NotaFiscal extends Documento {
    private String nomeCliente;
    private String CPF;
    private List<String> listaItens = new ArrayList<>();
    private List<Double> listaValores = new ArrayList<>();
    private double total;

    public NotaFiscal(GeradorArquivo gerador, String nomeCliente, String CPF) {
        super(gerador);
        this.nomeCliente = nomeCliente;
        this.CPF = CPF;
    }

    public void adicionarItem(String item, double valor) {
        listaItens.add(item);
        listaValores.add(valor);
        total += valor;
    }

    @Override
    public void gerar() {
        String dados = "NOTA FISCAL\n" +
                "Cliente: " + nomeCliente + " | CPF: " + CPF + "\n" +
                "Itens:\n";
        for (int i = 0; i < listaItens.size(); i++) {
            dados += " - " + listaItens.get(i) + ": R$ " + listaValores.get(i) + "\n";
        }
        dados += "TOTAL: R$ " + total;

        gerador.escrever(dados);
    }
}