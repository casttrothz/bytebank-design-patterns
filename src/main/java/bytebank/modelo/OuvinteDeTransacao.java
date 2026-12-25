package bytebank.modelo;

/** Papel de "Observer": quem implementa é avisado a cada transação da conta. */
public interface OuvinteDeTransacao {
    void aoOcorrer(Transacao transacao);
}
