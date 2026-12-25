package bytebank.excecoes;

/** Raiz de todas as falhas de regra de negócio do banco. */
public class BancoException extends RuntimeException {
    public BancoException(String mensagem) {
        super(mensagem);
    }
}
