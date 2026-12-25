package bytebank.modelo;

import java.time.LocalDateTime;

public record Transacao(String conta, TipoTransacao tipo, int valor, int saldoApos, LocalDateTime quando) {
}
