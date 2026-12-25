package bytebank.observer;

import bytebank.modelo.OuvinteDeTransacao;
import bytebank.modelo.TipoTransacao;
import bytebank.modelo.Transacao;
import java.io.PrintStream;

/** Observer que imprime um alerta quando um saque chega a um valor mínimo. */
public class AlertaSaqueGrande implements OuvinteDeTransacao {
    private final PrintStream saida;
    private final int limiar;

    public AlertaSaqueGrande(PrintStream saida, int limiar) {
        this.saida = saida;
        this.limiar = limiar;
    }

    @Override
    public void aoOcorrer(Transacao t) {
        if (t.tipo() == TipoTransacao.SAQUE && t.valor() >= limiar) {
            saida.println("[ALERTA] Saque grande de " + t.valor() + " na conta " + t.conta());
        }
    }
}
