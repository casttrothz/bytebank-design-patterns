package bytebank.validacao;

import bytebank.excecoes.SaldoInsuficienteException;
import bytebank.modelo.Conta;

public class ValidadorSaldoSuficiente extends Validador {
    @Override
    protected void verificar(Conta conta, int valor) {
        if (valor > conta.getSaldo()) {
            throw new SaldoInsuficienteException(conta.getSaldo(), valor);
        }
    }
}
