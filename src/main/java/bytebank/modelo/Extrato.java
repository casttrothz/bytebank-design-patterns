package bytebank.modelo;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Observer que guarda o histórico de transações de uma conta. */
public class Extrato implements OuvinteDeTransacao {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private final List<Transacao> transacoes = new ArrayList<>();

    @Override
    public void aoOcorrer(Transacao transacao) {
        transacoes.add(transacao);
    }

    public List<Transacao> getTransacoes() {
        return Collections.unmodifiableList(transacoes);
    }

    public String formatar() {
        if (transacoes.isEmpty()) {
            return "Nenhuma transacao registrada.";
        }
        StringBuilder sb = new StringBuilder();
        for (Transacao t : transacoes) {
            sb.append(String.format("%s | %-22s | valor %6d | saldo %6d%n",
                    t.quando().format(FORMATO), t.tipo(), t.valor(), t.saldoApos()));
        }
        return sb.toString().stripTrailing();
    }
}
