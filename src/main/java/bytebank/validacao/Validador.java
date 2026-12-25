package bytebank.validacao;

import bytebank.modelo.Conta;

/**
 * Padrão Chain of Responsibility: cada validador checa UMA regra e, se passar,
 * entrega para o próximo elo da cadeia. O primeiro que falhar lança a exceção.
 */
public abstract class Validador {
    private Validador proximo;

    /** Define o próximo elo e o devolve, para permitir encadear em sequência. */
    public Validador encadear(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public final void validar(Conta conta, int valor) {
        verificar(conta, valor);
        if (proximo != null) {
            proximo.validar(conta, valor);
        }
    }

    protected abstract void verificar(Conta conta, int valor);
}
