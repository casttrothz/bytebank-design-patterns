package bytebank.excecoes;

public class SaldoInsuficienteException extends BancoException {
    public SaldoInsuficienteException(int saldo, int valor) {
        super("saldo insuficiente (saldo " + saldo + ", valor " + valor + ")");
    }
}
