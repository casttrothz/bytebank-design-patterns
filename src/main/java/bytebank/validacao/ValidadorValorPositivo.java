package bytebank.validacao;

import bytebank.excecoes.ValorInvalidoException;
import bytebank.modelo.Conta;

public class ValidadorValorPositivo extends Validador {
    @Override
    protected void verificar(Conta conta, int valor) {
        if (valor <= 0) {
            throw new ValorInvalidoException();
        }
    }
}
