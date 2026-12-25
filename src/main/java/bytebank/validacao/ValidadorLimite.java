package bytebank.validacao;

import bytebank.excecoes.LimiteExcedidoException;
import bytebank.modelo.Conta;

/** Limita o total acumulado de saídas (saques + transferências enviadas) da conta. */
public class ValidadorLimite extends Validador {
    private final long limite;

    public ValidadorLimite(long limite) {
        this.limite = limite;
    }

    @Override
    protected void verificar(Conta conta, int valor) {
        if (conta.getTotalDebitado() + valor > limite) {
            throw new LimiteExcedidoException(limite);
        }
    }
}
